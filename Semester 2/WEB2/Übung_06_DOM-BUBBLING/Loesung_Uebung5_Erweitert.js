// 1. Neuen Abschnitt (section) mit h2 und p hinzufügen
const container = document.getElementById('container');

// Erstelle eine neue Section
const newSection = document.createElement('section');

// Erstelle einen Titel für die Section
const sectionTitle = document.createElement('h2');
sectionTitle.textContent = 'Dynamischer Abschnitt';

// Erstelle einen Absatz für die Section
const sectionParagraph = document.createElement('p');
sectionParagraph.textContent = 'Dies ist ein Absatz im dynamisch erstellten Abschnitt.';

// Füge den Titel und Absatz der Section hinzu
newSection.appendChild(sectionTitle);
newSection.appendChild(sectionParagraph);

// Füge die Section dem Container hinzu
container.appendChild(newSection);

// 2. Eine Liste mit 3 Aufgaben erstellen
const taskList = document.createElement('ul');

const tasks = ['Aufgabe 1', 'Aufgabe 2', 'Aufgabe 3'];

tasks.forEach(function (task) {
    const listItem = document.createElement('li');
    listItem.textContent = task;
    taskList.appendChild(listItem);
});

// Füge die Liste dem Container hinzu
container.appendChild(taskList);

// 3. Schaltfläche hinzufügen, die ein neues Listenelement zur Liste hinzufügt
const addButton = document.createElement('button');
addButton.textContent = 'Neue Aufgabe hinzufügen';
let counter = 4;

addButton.addEventListener('click', function () {
    const newTask = document.createElement('li');
    newTask.textContent = 'Aufgabe '+counter;
    taskList.appendChild(newTask);
    counter++;
});

// Füge die Schaltfläche dem Container hinzu
container.appendChild(addButton);

// 4. Ein dynamisches Bild hinzufügen
const image = document.createElement('img');
image.src = 'https://www.britannica.com/animal/cat';
image.alt = 'Dynamisch hinzugefügtes Bild';

// Füge das Bild dem Container hinzu
container.appendChild(image);

// 5. Den Text eines vorhandenen Elements ändern
const existingParagraph = document.querySelector('p');
existingParagraph.textContent = 'Der Text dieses Paragraphen wurde dynamisch geändert!';

// 6. Bonus - löschen von Listenelemente über neuen Button
const delButton = document.createElement('button')
delButton.textContent = "Erstes Listenelement löschen";

//Funktion zum Button hinzufügen
delButton.addEventListener('click', function () {
    if (taskList.querySelector('li')) { //Prüfen ob es ein erstes Element gibt
        taskList.removeChild(taskList.querySelector('li')); //Entfernen des ersten Elements
    } else {
        //Solltees keine Elemente in der Liste mehr geben, warning ausgeben!
        alert('Keine Listenelemente mehr vorhanden!');
    }
});

//Schaltfläche dem Container hinzufügen
container.appendChild(delButton);

//Bild zwischen den Buttons entfernen und unten neu hinzufügen
container.removeChild(image);
container.appendChild(document.createElement('br')); //nur bzgl. newLine - workaround
container.appendChild(document.createElement('br')); //nur bzgl. newLine - workaround
container.appendChild(image);

// 7. Bonusaufgabe CSS-Änderungen
//Inline für addButton
addButton.style.backgroundColor = '#4CAF50';  // Grüner Hintergrund
addButton.style.color = 'white';              // Weißer Text
addButton.style.padding = '10px';             // Innenabstand
addButton.style.border = 'none';              // Kein Rahmen
addButton.style.cursor = 'pointer';           // Zeigt eine Hand beim Hover

//Inline für Bild: 
image.style.border = '12px solid #ccc';        // Grauer Rahmen
image.style.marginTop = '10px';               // Abstand zum Element darüber

//Inline für Listen
delButton.style.backgroundColor = '#f44336'; // Roter Hintergrund
delButton.style.color = 'white';             // Weißer Text
delButton.style.padding = '10px';            // Innenabstand
delButton.style.border = 'none';             // Kein Rahmen
delButton.style.cursor = 'pointer';          // Zeigt eine Hand beim Hover
delButton.style.marginTop = '10px';          // Abstand zum Bild

// ===================================================================
// ERWEITERUNG: EVENT DELEGATION
// Statt jedem <li> einen eigenen Listener zu geben, hängen wir EINEN
// Listener an das übergeordnete <ul> (taskList). Ein Klick auf ein <li>
// "blubbert" (Bubbling) nach oben zum <ul> und wird dort abgefangen.
// Vorteil: Auch Aufgaben, die erst später über den Button hinzugefügt
// werden, sind automatisch abgedeckt.
// ===================================================================
taskList.addEventListener('click', function (event) {
    // event.target = das Element, auf das WIRKLICH geklickt wurde
    // (event.currentTarget wäre immer das <ul>, auf dem der Listener hängt)
    const clicked = event.target;

    // Nur reagieren, wenn ein <li> getroffen wurde. Ohne diese Prüfung
    // würde ein Klick auf den <ul> selbst einen Fehler auslösen
    // (das <ul> ist kein Kind von sich selbst -> removeChild schlägt fehl).
    if (clicked.tagName !== 'LI') return;

    // 1. Zur Kontrolle zuerst in der Konsole ausgeben
    console.log('Angeklicktes Element:', clicked, '| Text:', clicked.textContent);

    // 2. Danach das angeklickte <li> löschen
    clicked.remove();
});

// ===================================================================
// Hilfsfunktion: schreibt eine Zeile in ein Log-Element auf der Seite
// ===================================================================
function log(element, text) {
    element.textContent += text + '\n';
}

// Hilfsfunktion: erzeugt ein Log-Feld (<div>) und hängt es an den Container
function createLog() {
    const logBox = document.createElement('div');
    logBox.style.cssText = 'background:#fff; padding:8px; min-height:40px; font-family:monospace; white-space:pre-line; border:1px dashed #888;';
    return logBox;
}

// ===================================================================
// SZENARIO A: BUBBLING STOPPEN
// Szenario: Eine Karte ist klickbar (öffnet Details). Darin liegen zwei
// "Löschen"-Buttons. Ohne Stopp blubbert der Klick vom Button zur Karte
// weiter und öffnet sie ungewollt mit.
// Lösung: event.stopPropagation() im Button-Handler beendet das Bubbling.
// ===================================================================
const titleA = document.createElement('h2');
titleA.textContent = 'Szenario A: Bubbling stoppen';

const card = document.createElement('div');
card.style.cssText = 'background:#dde; border:2px solid #888; padding:12px; margin:10px 0; cursor:pointer;';
card.appendChild(document.createTextNode('Karte (Klick = Karte öffnen) '));

const btnNoStop = document.createElement('button');
btnNoStop.textContent = 'Löschen (OHNE Stopp)';
const btnStop = document.createElement('button');
btnStop.textContent = 'Löschen (MIT stopPropagation)';
card.appendChild(btnNoStop);
card.appendChild(btnStop);

const logA = createLog();

// Handler auf dem äußeren Element (Bubbling-Phase = Standard)
card.addEventListener('click', function () {
    log(logA, 'Karte geöffnet (Card-Handler)');
});

// Button OHNE Stopp: erst Button-Handler, dann (Bubbling) Karten-Handler
btnNoStop.addEventListener('click', function () {
    log(logA, 'Button 1: gelöscht -> Event blubbert weiter!');
});

// Button MIT Stopp: nur der Button-Handler läuft
btnStop.addEventListener('click', function (event) {
    event.stopPropagation(); // Bubbling endet hier
    log(logA, 'Button 2: gelöscht -> Bubbling gestoppt, Karte bleibt zu');
});

container.appendChild(titleA);
container.appendChild(card);
container.appendChild(logA);

// ===================================================================
// SZENARIO B: CAPTURING STOPPEN
// Reihenfolge eines Events: 1. Capturing (außen -> innen), 2. Target,
// 3. Bubbling (innen -> außen).
// Szenario: Ein Container kann Klicks "sperren". Sein Listener wird mit
// dem dritten Parameter 'true' in der CAPTURING-Phase registriert und
// sieht das Event daher VOR dem Ziel-Button. Ist die Sperre aktiv, ruft
// er stopPropagation() auf -> der Button wird nie erreicht.
// ===================================================================
const titleB = document.createElement('h2');
titleB.textContent = 'Szenario B: Capturing stoppen';

const lockLabel = document.createElement('label');
const lockCheckbox = document.createElement('input');
lockCheckbox.type = 'checkbox';
lockLabel.appendChild(lockCheckbox);
lockLabel.appendChild(document.createTextNode(' Sperre aktiv'));

const lockWrapper = document.createElement('div');
lockWrapper.style.cssText = 'background:#fdd; border:2px solid #888; padding:12px; margin:10px 0;';
lockWrapper.appendChild(document.createTextNode('Container '));

const innerBtn = document.createElement('button');
innerBtn.textContent = 'Ziel-Button';
lockWrapper.appendChild(innerBtn);

const logB = createLog();

// Capturing-Listener (dritter Parameter = true)
lockWrapper.addEventListener('click', function (event) {
    log(logB, '1) Container: Capturing-Phase');
    if (lockCheckbox.checked) {
        event.stopPropagation(); // Capturing gestoppt: Button wird nie erreicht
        log(logB, '   -> Sperre aktiv: Event gestoppt, Button reagiert nicht');
    }
}, true);

// Ziel-Listener auf dem Button
innerBtn.addEventListener('click', function () {
    log(logB, '2) Button: Target-Phase erreicht');
});

// Bubbling-Listener auf dem Container (läuft nur, wenn nicht gestoppt)
lockWrapper.addEventListener('click', function () {
    log(logB, '3) Container: Bubbling-Phase');
});

container.appendChild(titleB);
container.appendChild(lockLabel);
container.appendChild(lockWrapper);
container.appendChild(logB);