const suitesData = [
    {
        id: 1,
        name: "Suite 1",
        reservations: [
            { id: "r1", guestName: "Alice", guests: 2, start: "12-15-2026", end: "12-16-2026" },
            { id: "r2", guestName: "Bob", guests: 1, start: "12-18-2026", end: "12-21-2026" }
        ]
    },
    {
        id: 2,
        name: "Suite 2",
        reservations: [
            { id: "r3", guestName: "Clara", guests: 2, start: "12-16-2026", end: "12-21-2026" }
        ]
    },
    {
        id: 3,
        name: "Suite 3",
        reservations: [
            { id: "r4", guestName: "David", guests: 2, start: "12-18-2026", end: "12-21-2026" },
            { id: "r5", guestName: "Elena", guests: 1, start: "12-22-2026", end: "12-23-2026" },
            { id: "r6", guestName: "Frank", guests: 2, start: "12-25-2026", end: "12-30-2026" }
        ]
    },
    {
        id: 4,
        name: "Suite 4",
        reservations: [
            { id: "r7", guestName: "Grace", guests: 1, start: "12-12-2026", end: "12-16-2026" }
        ]
    },
    {
        id: 5,
        name: "Suite 5",
        reservations: [
            { id: "r8", guestName: "Henry", guests: 2, start: "12-15-2026", end: "12-18-2026" },
            { id: "r9", guestName: "Ivy", guests: 1, start: "12-21-2026", end: "12-21-2026" }
        ]
    },
    {
        id: 6,
        name: "Suite 6",
        reservations: [
            { id: "r10", guestName: "Jack", guests: 2, start: "12-11-2026", end: "12-14-2026" }
        ]
    }
];

const MONTHS = [
    "January", "February", "March", "April", "May", "June",
    "July", "August", "September", "October", "November", "December"
];

const suitesContainer = document.getElementById("suitesContainer");
const searchInput = document.getElementById("searchInput");
const reservationForm = document.getElementById("reservationForm");
const formTitle = document.getElementById("formTitle");
const editingIdInput = document.getElementById("editingId");
const originalSuiteIdInput = document.getElementById("originalSuiteId");
const guestNameInput = document.getElementById("guestName");
const suiteSelect = document.getElementById("suiteSelect");
const guestCountSelect = document.getElementById("guestCount");
const startDateInput = document.getElementById("startDate");
const endDateInput = document.getElementById("endDate");
const statusMessage = document.getElementById("statusMessage");
const deleteBtn = document.getElementById("deleteBtn");
const reserveBtn = document.getElementById("reserveBtn");

function parseStrictDate(dateStr) {
    const parts = dateStr.trim().split("-");
    if (parts.length !== 3) {
        return null;
    }

    const monthStr = parts[0];
    const dayStr = parts[1];
    const yearStr = parts[2];

    if (monthStr.length !== 2 || dayStr.length !== 2 || yearStr.length !== 4) {
        return null;
    }

    const month = Number(monthStr);
    const day = Number(dayStr);
    const year = Number(yearStr);

    if (isNaN(month) || isNaN(day) || isNaN(year)) {
        return null;
    }

    if (month < 1 || month > 12 || day < 1 || day > 31) {
        return null;
    }

    const date = new Date(year, month - 1, day);
    if (
        date.getFullYear() !== year ||
        date.getMonth() !== month - 1 ||
        date.getDate() !== day
    ) {
        return null;
    }

    date.setHours(0, 0, 0, 0);
    return date;
}

function getTodayMidnight() {
    const today = new Date();
    today.setHours(0, 0, 0, 0);
    return today;
}

function validateDateOrderOnInput() {
    const today = getTodayMidnight();
    const start = parseStrictDate(startDateInput.value);
    const end = parseStrictDate(endDateInput.value);

    if ((start && start < today) || (end && end < today)) {
        setStatus("Cannot book a date that has already passed.", "error");
        return false;
    }

    if (start && end && start > end) {
        setStatus("Start date cannot be later than End date.", "error");
        return false;
    }

    if (statusMessage.classList.contains("error")) {
        setStatus("", "");
    }

    return true;
}


function formatDisplayRange(startStr, endStr) {
    const start = parseStrictDate(startStr);
    const end = parseStrictDate(endStr);

    if (!start || !end) {
        return startStr + " to " + endStr;
    }

    const startMonth = MONTHS[start.getMonth()];
    const endMonth = MONTHS[end.getMonth()];
    const startDay = start.getDate();
    const endDay = end.getDate();

    if (start.getFullYear() === end.getFullYear() && startMonth === endMonth) {
        return startMonth + " " + startDay + "-" + endDay;
    }

    return startMonth + " " + startDay + " - " + endMonth + " " + endDay;
}

function hasDateConflict(suiteId, newStart, newEnd, ignoreReservationId) {
    const suite = suitesData.find(function (s) {
        return s.id === suiteId;
    });

    if (!suite) {
        return false;
    }

    return suite.reservations.some(function (res) {
        if (ignoreReservationId && res.id === ignoreReservationId) {
            return false;
        }

        const existingStart = parseStrictDate(res.start);
        const existingEnd = parseStrictDate(res.end);

        return newStart <= existingEnd && newEnd >= existingStart;
    });
}

function setStatus(message, type) {
    statusMessage.textContent = message;
    statusMessage.className = "status-message " + type;
}

function loadReservationForEdit(suiteId, reservation) {
    editingIdInput.value = reservation.id;
    originalSuiteIdInput.value = String(suiteId);

    guestNameInput.value = reservation.guestName;
    suiteSelect.value = String(suiteId);
    guestCountSelect.value = String(reservation.guests);
    startDateInput.value = reservation.start;
    endDateInput.value = reservation.end;

    formTitle.textContent = "Edit Reservation";
    reserveBtn.textContent = "Update";
    setStatus("Editing " + reservation.guestName + "'s booking.", "success");
}

function resetForm(clearMessage) {
    reservationForm.reset();
    editingIdInput.value = "";
    originalSuiteIdInput.value = "";
    formTitle.textContent = "Reservations";
    reserveBtn.textContent = "Reserve";

    if (clearMessage) {
        setStatus("", "");
    }
}

function renderSuites(filterQuery) {
    const query = (filterQuery || "").trim().toLowerCase();
    suitesContainer.innerHTML = "";

    suitesData.forEach(function (suite) {
        const suiteNameMatches = suite.name.toLowerCase().includes(query);

        const matchingReservations = suite.reservations.filter(function (res) {
            if (!query || suiteNameMatches) {
                return true;
            }

            const formattedRange = formatDisplayRange(res.start, res.end).toLowerCase();
            const guestMatches = res.guestName.toLowerCase().includes(query);

            return (
                guestMatches ||
                formattedRange.includes(query) ||
                res.start.includes(query) ||
                res.end.includes(query)
            );
        });

        if (query && !suiteNameMatches && matchingReservations.length === 0) {
            return;
        }

        const card = document.createElement("article");
        card.className = "suite-card";

        const title = document.createElement("h3");
        title.textContent = suite.name;
        card.appendChild(title);

        const label = document.createElement("p");
        label.className = "reservations-label";
        label.textContent = "Reservations:";
        card.appendChild(label);

        if (matchingReservations.length === 0) {
            const emptyNote = document.createElement("p");
            emptyNote.className = "empty-note";
            emptyNote.textContent = "No reservations";
            card.appendChild(emptyNote);
        } else {
            const list = document.createElement("ul");
            list.className = "reservation-list";

            matchingReservations.forEach(function (res) {
                const item = document.createElement("li");
                item.className = "reservation-item";

                const textSpan = document.createElement("span");
                textSpan.className = "reservation-text";
                textSpan.textContent = "-" + formatDisplayRange(res.start, res.end);
                textSpan.title =
                    "Guest: " + res.guestName + " (" + res.guests + ") | " + res.start + " to " + res.end;

                const editBtn = document.createElement("button");
                editBtn.type = "button";
                editBtn.className = "edit-btn";
                editBtn.textContent = "✎";
                editBtn.setAttribute("aria-label", "Edit reservation for " + suite.name);

                editBtn.addEventListener("click", function () {
                    loadReservationForEdit(suite.id, res);
                });

                item.appendChild(textSpan);
                item.appendChild(editBtn);
                list.appendChild(item);
            });

            card.appendChild(list);
        }

        suitesContainer.appendChild(card);
    });
}



reservationForm.addEventListener("submit", function (event) {
    event.preventDefault();

    const guestName = guestNameInput.value.trim();
    const targetSuiteId = Number(suiteSelect.value);
    const guests = Number(guestCountSelect.value);
    const startStr = startDateInput.value.trim();
    const endStr = endDateInput.value.trim();
    const editingId = editingIdInput.value;
    const originalSuiteId = Number(originalSuiteIdInput.value);

    if (!guestName) {
        setStatus("Please enter a guest name.", "error");
        return;
    }

    if (guests < 1 || guests > 2) {
        setStatus("Only 1 or 2 guests are allowed per suite.", "error");
        return;
    }

    const startDate = parseStrictDate(startStr);
    const endDate = parseStrictDate(endStr);

    if (!startDate || !endDate) {
        setStatus("Dates must follow the valid MM-DD-YYYY format.", "error");
        return;
    }

    const today = getTodayMidnight();
    if (startDate < today || endDate < today) {
        setStatus("Cannot reserve a date that has already passed.", "error");
        return;
    }

    if (startDate > endDate) {
        setStatus("Start date cannot be farther in the future than End date.", "error");
        return;
    }

    if (hasDateConflict(targetSuiteId, startDate, endDate, editingId || null)) {
        setStatus("Date conflict: Suite " + targetSuiteId + " is already booked during those dates.", "error");
        return;
    }

    const targetSuite = suitesData.find(function (s) {
        return s.id === targetSuiteId;
    });

    if (editingId) {
        if (originalSuiteId && originalSuiteId !== targetSuiteId) {
            const oldSuite = suitesData.find(function (s) {
                return s.id === originalSuiteId;
            });
            if (oldSuite) {
                oldSuite.reservations = oldSuite.reservations.filter(function (r) {
                    return r.id !== editingId;
                });
            }
            targetSuite.reservations.push({
                id: editingId,
                guestName: guestName,
                guests: guests,
                start: startStr,
                end: endStr
            });
        } else {
            const existing = targetSuite.reservations.find(function (r) {
                return r.id === editingId;
            });
            if (existing) {
                existing.guestName = guestName;
                existing.guests = guests;
                existing.start = startStr;
                existing.end = endStr;
            }
        }
        targetSuite.reservations.sort(function (a, b) {
            return parseStrictDate(a.start) - parseStrictDate(b.start);
        });
        resetForm(false);
        setStatus("Reservation updated successfully.", "success");
    } else {
        targetSuite.reservations.push({
            id: "r_" + Date.now(),
            guestName: guestName,
            guests: guests,
            start: startStr,
            end: endStr
        });
        targetSuite.reservations.sort(function (a, b) {
            return parseStrictDate(a.start) - parseStrictDate(b.start);
        });
        resetForm(false);
        setStatus("Reserved Suite " + targetSuiteId + " for " + guestName + ".", "success");
    }
    renderSuites(searchInput.value);
});
searchInput.addEventListener("input", function (e) {
    renderSuites(e.target.value);
});
startDateInput.addEventListener("input", validateDateOrderOnInput);
endDateInput.addEventListener("input", validateDateOrderOnInput);
deleteBtn.addEventListener("click", function () {
    const editingId = editingIdInput.value;
    const originalSuiteId = Number(originalSuiteIdInput.value);
    if (!editingId) {
        resetForm(false);
        setStatus("Select a reservation using the pencil icon to delete it.", "error");
        return;
    }
    const suite = suitesData.find(function (s) {
        return s.id === originalSuiteId;
    });
    if (suite) {
        suite.reservations = suite.reservations.filter(function (res) {
            return res.id !== editingId;
        });
    }
    resetForm(false);
    setStatus("Reservation deleted successfully.", "success");
    renderSuites(searchInput.value);
});
renderSuites("");