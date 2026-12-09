using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Linq;
using System.Runtime.CompilerServices;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Media;

namespace MovieReviewSystem.Models
{
    public class MovieReview : INotifyPropertyChanged
    {
        private const int MaxLength = 100;

        private string _title = "";
        private int _rating = 5;
        private bool _isSpoiler;
        private string _reviewText = "";
        private double _ticketPrice = 10;
        private Boolean _isReadOnly = false;

        public event PropertyChangedEventHandler PropertyChanged;

        private void OnPropertyChanged([CallerMemberName] string name = null)
            => PropertyChanged.Invoke(this, new PropertyChangedEventArgs(name));

        public string Title
        {
            get => _title;
            set
            {
                _title = value;
                OnPropertyChanged();
                OnPropertyChanged(nameof(CanSubmit)); // title affects submit button
            }
        }

        public int Rating
        {
            get => _rating;
            set
            {
                _rating = value;
                OnPropertyChanged();
                OnPropertyChanged(nameof(Smiley));      // logic 1: smiley
                OnPropertyChanged(nameof(RatingBrush)); // logic 1: color
            }
        }

        public bool IsSpoiler
        {
            get => _isSpoiler;
            set { _isSpoiler = value; OnPropertyChanged(); }
        }

        public string ReviewText
        {
            get => _reviewText;
            set
            {
                _reviewText = value;
                OnPropertyChanged();
                OnPropertyChanged(nameof(CharCountText)); // logic 2: counter
                OnPropertyChanged(nameof(CounterBrush));
                OnPropertyChanged(nameof(CanSubmit));     // logic 3: submit
            }
        }

        public double TicketPrice
        {
            get => _ticketPrice;
            set { _ticketPrice = value; OnPropertyChanged(); }
        }

        // after submitting, the form becomes read only
        public bool IsReadOnly
        {
            get => _isReadOnly;
            set { _isReadOnly = value; OnPropertyChanged(); }
        }

        // read-only properties derived from the others
        public string Smiley => Rating >= 9 ? "😍" : Rating >= 7 ? "🙂" : Rating >= 4 ? "😐" : Rating >= 2 ? "😴" : "💀";

        public Brush RatingBrush => Rating >= 7 ? Brushes.LightGreen
                                  : Rating >= 4 ? Brushes.LightYellow
                                  : Brushes.LightCoral;


        public string CharCountText => $"{ReviewText.Length}/{MaxLength}";

        public Brush CounterBrush => ReviewText.Length > MaxLength ? Brushes.Red : Brushes.Gray;

        public bool CanSubmit => !string.IsNullOrWhiteSpace(Title) && ReviewText.Length <= MaxLength;

    }
}