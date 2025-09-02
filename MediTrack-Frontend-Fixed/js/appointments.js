const appointmentForm = document.getElementById('appointmentForm');
const appointmentsList = document.getElementById('appointmentsList');

async function loadAppointments() {
    try {
        const res = await fetch('http://localhost:8080/api/appointments');
        const data = await res.json();
        appointmentsList.innerHTML = '';
        data.forEach(a => {
            const div = document.createElement('div');
            div.className = "appointment-card";

            // ✅ Format date
            const formattedDate = a.date
                ? new Date(a.date).toLocaleDateString()
                : "N/A";

            // ✅ Format time in AM/PM
            const formattedTime = a.time
                ? new Date(`1970-01-01T${a.time}`).toLocaleTimeString([], {
                    hour: '2-digit',
                    minute: '2-digit',
                    hour12: true
                })
                : "N/A";

            // ✅ Show in label:value format
            div.innerHTML = `
                <p><strong>Doctor:</strong> ${a.doctor || "N/A"}</p>
                <p><strong>Patient:</strong> ${a.patient || "N/A"}</p>
                <p><strong>Date:</strong> ${formattedDate}</p>
                <p><strong>Time:</strong> ${formattedTime}</p>
            `;

            appointmentsList.appendChild(div);
        });
    } catch (err) {
        console.error("Error loading appointments:", err);
    }
}

appointmentForm.addEventListener('submit', async e => {
    e.preventDefault();
    const doctor = document.getElementById('doctor').value;
    const patient = document.getElementById('patient').value;
    const date = document.getElementById('date').value;
    const time = document.getElementById('time').value;

    const appointment = { doctor, patient, date, time };

    try {
        const res = await fetch('http://localhost:8080/api/appointments', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(appointment)
        });
        if (res.ok) {
            loadAppointments();
            appointmentForm.reset();
        } else {
            console.error("Failed to save appointment", await res.text());
        }
    } catch (err) {
        console.error("Error saving appointment:", err);
    }
});

loadAppointments();


































