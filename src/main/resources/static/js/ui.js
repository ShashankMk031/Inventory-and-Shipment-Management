// Toast notification system with icon support and stacking
let toastContainer = null;
let toastCounter = 0;

function showToast(message, type = 'info') {
  // Create toast container if it doesn't exist
  if (!toastContainer) {
    toastContainer = document.createElement('div');
    toastContainer.className = 'toast-container';
    toastContainer.style.cssText = `
      position: fixed;
      right: 16px;
      bottom: 16px;
      z-index: 1000;
      display: flex;
      flex-direction: column;
      gap: 12px;
      pointer-events: none;
    `;
    document.body.appendChild(toastContainer);
  }

  // Create toast element
  const toast = document.createElement('div');
  toast.className = `toast ${type}`;
  toast.style.cssText = `
    pointer-events: auto;
    transform: translateX(400px);
    opacity: 0;
  `;
  
  // Get icon based on type
  const icons = {
    success: `<svg width="20" height="20" viewBox="0 0 20 20" fill="none" xmlns="http://www.w3.org/2000/svg">
      <path d="M10 0C4.48 0 0 4.48 0 10C0 15.52 4.48 20 10 20C15.52 20 20 15.52 20 10C20 4.48 15.52 0 10 0ZM8 15L3 10L4.41 8.59L8 12.17L15.59 4.58L17 6L8 15Z" fill="#10b981"/>
    </svg>`,
    error: `<svg width="20" height="20" viewBox="0 0 20 20" fill="none" xmlns="http://www.w3.org/2000/svg">
      <path d="M10 0C4.48 0 0 4.48 0 10C0 15.52 4.48 20 10 20C15.52 20 20 15.52 20 10C20 4.48 15.52 0 10 0ZM11 15H9V13H11V15ZM11 11H9V5H11V11Z" fill="#ef4444"/>
    </svg>`,
    warning: `<svg width="20" height="20" viewBox="0 0 20 20" fill="none" xmlns="http://www.w3.org/2000/svg">
      <path d="M1 17H19L10 2L1 17ZM11 14H9V12H11V14ZM11 10H9V6H11V10Z" fill="#f59e0b"/>
    </svg>`,
    info: `<svg width="20" height="20" viewBox="0 0 20 20" fill="none" xmlns="http://www.w3.org/2000/svg">
      <path d="M10 0C4.48 0 0 4.48 0 10C0 15.52 4.48 20 10 20C15.52 20 20 15.52 20 10C20 4.48 15.52 0 10 0ZM11 15H9V9H11V15ZM11 7H9V5H11V7Z" fill="#3b82f6"/>
    </svg>`
  };

  const icon = icons[type] || icons.info;
  
  toast.innerHTML = `
    <div style="display: flex; align-items: center; gap: 12px;">
      <div style="flex-shrink: 0;">${icon}</div>
      <div style="flex: 1; font-size: 14px;">${message}</div>
    </div>
  `;

  // Add to container
  toastContainer.appendChild(toast);

  // Trigger slide-in animation
  requestAnimationFrame(() => {
    requestAnimationFrame(() => {
      toast.style.transform = 'translateX(0)';
      toast.style.opacity = '1';
      toast.style.transition = 'all 0.3s ease';
    });
  });

  // Auto-dismiss after 3 seconds
  setTimeout(() => {
    toast.style.transform = 'translateX(400px)';
    toast.style.opacity = '0';
    setTimeout(() => {
      if (toast.parentNode) {
        toast.parentNode.removeChild(toast);
      }
      // Clean up container if empty
      if (toastContainer && toastContainer.children.length === 0) {
        toastContainer.remove();
        toastContainer = null;
      }
    }, 300);
  }, 3000);
}

function renderNav(active = '') {
  const nav = document.createElement('div');
  nav.className = 'nav';
  nav.innerHTML = `
    <a class="brand" href="/static/welcome.html">
      <img src="/static/img/logo.svg" alt="Logo">
      <strong>Inventory & Shipments</strong>
    </a>
    <button class="nav-toggle" aria-label="Toggle navigation" onclick="toggleNav()">
      <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor">
        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 6h16M4 12h16M4 18h16" />
      </svg>
    </button>
    <div class="links" id="nav-links">
      <a class="btn" href="/static/dashboard.html">Dashboard</a>
    </div>
  `;
  document.body.prepend(nav);
}

// Toggle mobile navigation
function toggleNav() {
  const links = document.getElementById('nav-links');
  if (links) {
    links.classList.toggle('active');
  }
}

// Close mobile nav when clicking outside
document.addEventListener('click', (e) => {
  const nav = document.querySelector('.nav');
  const links = document.getElementById('nav-links');
  const toggle = document.querySelector('.nav-toggle');
  
  if (links && links.classList.contains('active') && 
      nav && !nav.contains(e.target)) {
    links.classList.remove('active');
  }
});

// Close mobile nav on window resize to desktop
window.addEventListener('resize', () => {
  const links = document.getElementById('nav-links');
  if (links && window.innerWidth > 768) {
    links.classList.remove('active');
  }
});



// Confirmation dialog for delete operations
function showConfirmDialog(message, onConfirm, onCancel) {
  // Create overlay
  const overlay = document.createElement('div');
  overlay.className = 'confirm-overlay';
  overlay.style.cssText = `
    position: fixed;
    inset: 0;
    background: rgba(15, 23, 42, 0.8);
    backdrop-filter: blur(4px);
    display: flex;
    align-items: center;
    justify-content: center;
    z-index: 2000;
    animation: fadeIn 0.2s ease;
  `;

  // Create dialog
  const dialog = document.createElement('div');
  dialog.className = 'confirm-dialog';
  dialog.style.cssText = `
    background: #1e293b;
    border: 1px solid #334155;
    border-radius: 12px;
    padding: 24px;
    max-width: 400px;
    width: 90%;
    box-shadow: 0 20px 25px -5px rgba(0, 0, 0, 0.3);
    animation: slideIn 0.25s ease;
  `;

  dialog.innerHTML = `
    <div style="margin-bottom: 20px;">
      <div style="display: flex; align-items: center; gap: 12px; margin-bottom: 12px;">
        <svg width="24" height="24" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
          <path d="M1 21H23L12 2L1 21ZM13 18H11V16H13V18ZM13 14H11V10H13V14Z" fill="#f59e0b"/>
        </svg>
        <h3 style="margin: 0; font-size: 18px; color: #f1f5f9;">Confirm Action</h3>
      </div>
      <p style="margin: 0; color: #cbd5e1; font-size: 14px; line-height: 1.5;">${message}</p>
    </div>
    <div style="display: flex; gap: 12px; justify-content: flex-end;">
      <button class="btn-cancel" style="
        background: #334155;
        color: #f1f5f9;
        border: 1px solid #475569;
        border-radius: 8px;
        padding: 10px 16px;
        font-size: 14px;
        font-weight: 500;
        cursor: pointer;
        transition: all 0.15s ease;
      ">Cancel</button>
      <button class="btn-confirm" style="
        background: #ef4444;
        color: white;
        border: none;
        border-radius: 8px;
        padding: 10px 16px;
        font-size: 14px;
        font-weight: 500;
        cursor: pointer;
        transition: all 0.15s ease;
      ">Confirm</button>
    </div>
  `;

  overlay.appendChild(dialog);
  document.body.appendChild(overlay);

  // Add hover effects
  const cancelBtn = dialog.querySelector('.btn-cancel');
  const confirmBtn = dialog.querySelector('.btn-confirm');

  cancelBtn.addEventListener('mouseenter', () => {
    cancelBtn.style.background = '#475569';
  });
  cancelBtn.addEventListener('mouseleave', () => {
    cancelBtn.style.background = '#334155';
  });

  confirmBtn.addEventListener('mouseenter', () => {
    confirmBtn.style.background = '#dc2626';
  });
  confirmBtn.addEventListener('mouseleave', () => {
    confirmBtn.style.background = '#ef4444';
  });

  // Handle cancel
  const handleCancel = () => {
    overlay.style.opacity = '0';
    setTimeout(() => {
      overlay.remove();
    }, 200);
    if (onCancel) onCancel();
  };

  // Handle confirm
  const handleConfirm = () => {
    overlay.style.opacity = '0';
    setTimeout(() => {
      overlay.remove();
    }, 200);
    if (onConfirm) onConfirm();
  };

  cancelBtn.addEventListener('click', handleCancel);
  confirmBtn.addEventListener('click', handleConfirm);
  overlay.addEventListener('click', (e) => {
    if (e.target === overlay) handleCancel();
  });

  // Handle escape key
  const handleEscape = (e) => {
    if (e.key === 'Escape') {
      handleCancel();
      document.removeEventListener('keydown', handleEscape);
    }
  };
  document.addEventListener('keydown', handleEscape);
}

// Loading state management for buttons
function setButtonLoading(button, isLoading) {
  if (isLoading) {
    // Store original content
    button.dataset.originalContent = button.innerHTML;
    button.dataset.originalDisabled = button.disabled;
    
    // Set loading state
    button.disabled = true;
    button.classList.add('loading');
    
    // Add spinner
    button.innerHTML = `
      <span style="display: inline-flex; align-items: center; gap: 8px;">
        <svg width="16" height="16" viewBox="0 0 16 16" fill="none" xmlns="http://www.w3.org/2000/svg" style="animation: spin 0.6s linear infinite;">
          <circle cx="8" cy="8" r="6" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-dasharray="30" stroke-dashoffset="10" opacity="0.3"/>
          <circle cx="8" cy="8" r="6" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-dasharray="10 30"/>
        </svg>
        <span>Loading...</span>
      </span>
    `;
  } else {
    // Restore original state
    if (button.dataset.originalContent) {
      button.innerHTML = button.dataset.originalContent;
      button.disabled = button.dataset.originalDisabled === 'true';
      button.classList.remove('loading');
      delete button.dataset.originalContent;
      delete button.dataset.originalDisabled;
    }
  }
}

// Helper function to wrap async operations with loading state
async function withLoading(button, asyncFn) {
  setButtonLoading(button, true);
  try {
    await asyncFn();
  } finally {
    setButtonLoading(button, false);
  }
}
