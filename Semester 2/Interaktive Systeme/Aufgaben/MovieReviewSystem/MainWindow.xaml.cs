using System;
using System.Collections.Generic;
using System.Linq;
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
using MovieReviewSystem.Models;

namespace MovieReviewSystem
{
    public partial class MainWindow : Window
    {
        private static MovieReview review;
        public MainWindow()
        {
            InitializeComponent();

            review = new MovieReview();
            this.DataContext = review;
        }
    }
}
