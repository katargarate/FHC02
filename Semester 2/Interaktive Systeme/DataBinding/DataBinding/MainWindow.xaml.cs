using DataBinding.Models;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Reflection;
using System.Text;
using System.Threading.Tasks;
using System.Windows;
using System.Windows.Controls;
using System.Windows.Data;
using System.Windows.Documents;
using System.Windows.Input;
using System.Windows.Media;
using System.Windows.Media.Imaging;
using System.Windows.Navigation;
using System.Windows.Shapes;

namespace DataBinding
{
    
    public partial class MainWindow : Window
    {
        private Rechteck meinRechteck;
        private string[] Sprueche =
        {
            "Der frühe Vogel fängt den Wurm.",
            "Wer rastet, der rostet.",
            "Übung macht den Meister.",
            "Aller Anfang ist schwer.",
            "In der Kürze liegt die Würze."
        };

        public MainWindow()
        {
            // Baut den visuellen Tree auf - Textboxen, Button, Label, etc.
            InitializeComponent();

            // Danach DataContext setzen, damit die Bindings funktionieren
            this.meinRechteck = new Rechteck(200, 490, "Red");
            this.DataContext = meinRechteck; 
        }

        private void getSpruchDesTages(object sender, RoutedEventArgs e)
        {
            meinRechteck.SpruchDesTages = Sprueche[new Random().Next(0, Sprueche.Length)];
        }
    }
}
