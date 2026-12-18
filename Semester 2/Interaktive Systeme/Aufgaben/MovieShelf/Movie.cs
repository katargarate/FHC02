using System.ComponentModel;

namespace MovieShelf
{
    public class Movie : INotifyPropertyChanged
    {
        private string title;
        private int rating;

        public event PropertyChangedEventHandler PropertyChanged;

        public string Title
        {
            get { return title; }
            set
            {
                title = value;
                PropertyChanged?.Invoke(this, new PropertyChangedEventArgs("Title"));
            }
        }

        public int Rating
        {
            get { return rating; }
            set
            {
                rating = value;
                PropertyChanged?.Invoke(this, new PropertyChangedEventArgs("Rating"));
            }
        }
    }
}