using System;
using System.Collections.ObjectModel;
using System.Windows;

namespace PlantTracker
{
    public partial class MainWindow : Window
    {
        private ObservableCollection<Plant> plants = new ObservableCollection<Plant>();

        public MainWindow()
        {
            InitializeComponent();

            plants.Add(new Plant { Name = "Monstera", IntervalDays = 7, LastWatered = DateTime.Today.AddDays(-10) });
            plants.Add(new Plant { Name = "Kaktus", IntervalDays = 21, LastWatered = DateTime.Today.AddDays(-2) });
            plants.Add(new Plant { Name = "Basilikum", IntervalDays = 3, LastWatered = DateTime.Today.AddDays(-5) });
            DataContext = plants;
        }

        private void Neu_Click(object sender, RoutedEventArgs e)
        {
            Plant plant = new Plant { Name = "Neue Pflanze", IntervalDays = 7, LastWatered = DateTime.Today };
            plants.Add(plant);
            Liste.SelectedItem = plant;
        }

        private void Loeschen_Click(object sender, RoutedEventArgs e)
        {
            plants.Remove(Liste.SelectedItem as Plant);
        }

        private void Giessen_Click(object sender, RoutedEventArgs e)
        {
            if (Liste.SelectedItem is Plant plant)
            {
                plant.LastWatered = DateTime.Today;
                // Notify the UI that the LastWatered property has changed
                Liste.Items.Refresh();
            }
        }

    }
}
