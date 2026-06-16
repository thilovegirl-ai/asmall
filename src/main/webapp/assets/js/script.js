// script.js
document.addEventListener('DOMContentLoaded', function() {
    // Auto-dismiss alerts after 5 seconds
    const alerts = document.querySelectorAll('.alert:not(.alert-permanent)');
    alerts.forEach(function(alert) {
        setTimeout(function() {
            const closeBtn = alert.querySelector('.btn-close');
            if (closeBtn) {
                closeBtn.click();
            } else {
                alert.style.transition = 'opacity 0.5s';
                alert.style.opacity = '0';
                setTimeout(function() {
                    alert.remove();
                }, 500);
            }
        }, 5000);
    });

    // Like/Unlike buttons
    const likeBtns = document.querySelectorAll('.like-btn, .unlike-btn');
    likeBtns.forEach(function(btn) {
        btn.addEventListener('click', function(e) {
            e.preventDefault();
            const videoId = this.dataset.video;
            const action = this.dataset.action || 'like';
            
            // Disable button to prevent double-click
            this.disabled = true;
            const originalHtml = this.innerHTML;
            this.innerHTML = '<span class="spinner"></span> Đang xử lý...';
            
            fetch(contextPath + '/like', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/x-www-form-urlencoded',
                },
                body: 'videoId=' + encodeURIComponent(videoId) + '&action=' + encodeURIComponent(action)
            })
            .then(response => response.json())
            .then(data => {
                if (data.success) {
                    if (action === 'like') {
                        this.innerHTML = '<i class="bi bi-heart-fill"></i> Bỏ thích';
                        this.classList.remove('btn-outline-danger');
                        this.classList.add('btn-danger');
                        this.dataset.action = 'unlike';
                    } else {
                        this.innerHTML = '<i class="bi bi-heart"></i> Thích';
                        this.classList.remove('btn-danger');
                        this.classList.add('btn-outline-danger');
                        this.dataset.action = 'like';
                    }
                    // Show toast notification
                    showToast('Thành công!', action === 'like' ? 'Đã thích video' : 'Đã bỏ thích video', 'success');
                } else {
                    showToast('Lỗi!', data.error || 'Có lỗi xảy ra', 'danger');
                }
            })
            .catch(error => {
                console.error('Error:', error);
                showToast('Lỗi!', 'Không thể kết nối đến máy chủ', 'danger');
            })
            .finally(() => {
                this.disabled = false;
                this.innerHTML = originalHtml;
            });
        });
    });

    // Share form validation
    const shareForm = document.querySelector('form[action*="share"]');
    if (shareForm) {
        shareForm.addEventListener('submit', function(e) {
            const emails = document.getElementById('emails');
            if (emails) {
                const emailList = emails.value.split(/[,;]\s*/).filter(e => e.trim());
                if (emailList.length === 0) {
                    e.preventDefault();
                    showToast('Lỗi!', 'Vui lòng nhập ít nhất một email', 'danger');
                    return false;
                }
                // Validate email format
                const emailRegex = /^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$/;
                let invalidEmails = [];
                emailList.forEach(email => {
                    if (!emailRegex.test(email.trim())) {
                        invalidEmails.push(email.trim());
                    }
                });
                if (invalidEmails.length > 0) {
                    e.preventDefault();
                    showToast('Lỗi!', 'Email không hợp lệ: ' + invalidEmails.join(', '), 'danger');
                    return false;
                }
            }
        });
    }
});

// Toast notification
function showToast(title, message, type) {
    const toastContainer = document.getElementById('toastContainer') || createToastContainer();
    
    const toast = document.createElement('div');
    toast.className = `toast align-items-center text-white bg-${type} border-0`;
    toast.role = 'alert';
    toast.ariaLive = 'assertive';
    toast.ariaAtomic = 'true';
    
    toast.innerHTML = `
        <div class="d-flex">
            <div class="toast-body">
                <strong>${title}</strong> ${message}
            </div>
            <button type="button" class="btn-close btn-close-white me-2 m-auto" data-bs-dismiss="toast"></button>
        </div>
    `;
    
    toastContainer.appendChild(toast);
    const bsToast = new bootstrap.Toast(toast, {
        autohide: true,
        delay: 3000
    });
    bsToast.show();
    
    // Remove after hide
    toast.addEventListener('hidden.bs.toast', function() {
        this.remove();
    });
}

function createToastContainer() {
    const container = document.createElement('div');
    container.id = 'toastContainer';
    container.className = 'toast-container position-fixed bottom-0 end-0 p-3';
    document.body.appendChild(container);
    return container;
}

// Context path for AJAX calls
const contextPath = window.location.pathname.split('/').slice(0, 2).join('/') || '';

// Confirm delete function for admin
function confirmDelete(message) {
    return confirm(message || 'Bạn có chắc chắn muốn xóa?');
}