function showMessage() {
    alert("Hello from Bengaluru! 🚀\nYour Spring Boot app is working perfectly.");

    const btn = document.querySelector('button');
    btn.textContent = "Clicked! Nice work 👍";

    setTimeout(() => {
        btn.textContent = "Click Me";
    }, 2000);
}