using System.Windows;
using System.Windows.Controls;
using System.Windows.Data;

// DependencyProperties sind eigentlich wie normale Properties, nur dass WPF sie selbst verwaltet.
// Dadurch bekommt WPF mit, wenn sich ein Wert ändert, und kann die Anzeige automatisch aktualisieren.

// In meiner App habe ich zum Beispiel eine eigene DependencyProperty namens Status erstellt.
// Die Statusleiste ist daran gebunden. Wenn ich im Code den Text von Status ändere, sieht man das
// sofort unten im Fenster, ohne dass ich die Statusleiste extra aktualisieren muss.

namespace BasicWindowsApp
{
    public partial class MainWindow : Window
    {
        // Eigene DependencyProperty für den Statustext
        public static readonly DependencyProperty StatusProperty =
            DependencyProperty.Register(
                nameof(Status),           // Name
                typeof(string),           // Typ
                typeof(MainWindow),       // Besitzer
                new PropertyMetadata("Bereit")); // Standardwert

        public string Status
        {
            get { return (string)GetValue(StatusProperty); }
            set { SetValue(StatusProperty, value); }
        }

        public MainWindow()
        {
            InitializeComponent();

            // Statusleiste an die DependencyProperty binden
            StatusAnzeige.SetBinding(TextBlock.TextProperty,
                new Binding(nameof(Status)) { Source = this });
        }

        private void Hinzufuegen_Click(object sender, RoutedEventArgs e)
        {
            if (string.IsNullOrWhiteSpace(Eingabe.Text))
            {
                Status = "Bitte Text eingeben";
                return;
            }

            string praefix = Wichtig.IsChecked == true ? "! " : "";
            Liste.Items.Add(praefix + Eingabe.Text);
            Eingabe.Clear();
            Status = "Hinzugefügt";
        }

        private void Neu_Click(object sender, RoutedEventArgs e)
        {
            Liste.Items.Clear();
            Eingabe.Clear();
            Status = "Bereit";
        }

        private void Beenden_Click(object sender, RoutedEventArgs e)
        {
            Close();
        }
    }
}
