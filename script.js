// Form validation
document.querySelector('.contact-form').addEventListener('submit', function (e) {
    e.preventDefault(); // Prevent default form submission
  
    const name = document.querySelector('input[name="name"]').value.trim();
    const email = document.querySelector('input[name="email"]').value.trim();
    const phone = document.querySelector('input[name="Phone"]').value.trim();
    const message = document.querySelector('textarea[name="Message"]').value.trim();
  
    if (!name || !email) {
      alert("Please fill in at least your name and email.");
      return;
    }
  
    // Optionally validate email
    const emailPattern = /^[^ ]+@[^ ]+\.[a-z]{2,3}$/;
    if (!email.match(emailPattern)) {
      alert("Please enter a valid email address.");
      return;
    }
  
    // All good
    alert("Thanks for contacting us, " + name + "!");
    this.reset();
  });