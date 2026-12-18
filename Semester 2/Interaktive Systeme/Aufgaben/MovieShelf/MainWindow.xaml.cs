using System.Collections.ObjectModel;
using System.Windows;

namespace MovieShelf
{
    public partial class MainWindow : Window
    {
        private ObservableCollection<Movie> movies = new ObservableCollection<Movie>();

        public MainWindow()
        {
            InitializeComponent();

            movies.Add(new Movie { Title = "Inception", Rating = 9 });
            movies.Add(new Movie { Title = "Barbie", Rating = 7 });
            DataContext = movies;
        }

        private void Neu_Click(object sender, RoutedEventArgs e)
        {
            Movie movie = new Movie { Title = "Neuer Film" };
            movies.Add(movie);
            Liste.SelectedItem = movie;
        }

        private void Loeschen_Click(object sender, RoutedEventArgs e)
        {
            movies.Remove(Liste.SelectedItem as Movie);
        }
    }
}