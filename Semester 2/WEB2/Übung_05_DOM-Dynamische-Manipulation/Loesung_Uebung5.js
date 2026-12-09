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
image.src = 'https://cdn.casago.com/uploads/sites/26/fairway-park-baseball-field-150x150.jpg';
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

//BonusBonus - Wenn auf eine Aufgabe geklickt wird, dann soll diese direkt geloescht werden
let dieListe = document.getElementsByTagName('ul')[0];

dieListe.addEventListener('click', function(event) {
        console.log("Du hast auf "+ event.target.textContent + " geklickt");
        dieListe.removeChild(event.target);
})