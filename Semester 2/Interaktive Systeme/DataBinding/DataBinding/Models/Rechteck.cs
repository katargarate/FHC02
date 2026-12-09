using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace DataBinding.Models
{
	// POCO - PLAIN OLD C# Object
    internal class Rechteck : INotifyPropertyChanged	
    {
		private int _Laenge;
		public int Laenge
		{
			get { return _Laenge; }
			set { 
				_Laenge = value;
                // notify the UI that the property has changed
                // first check if the property changed event is not null, then raise the event
                if (PropertyChanged != null)
                {
                    // laenge has been changed, and so flaeche and umfang have changed too
                    PropertyChanged(this, new PropertyChangedEventArgs("Laenge"));
                    PropertyChanged(this, new PropertyChangedEventArgs("Flaeche"));
                    PropertyChanged(this, new PropertyChangedEventArgs("Umfang"));
                }
            }
		}

		private int _Breite;
		public int Breite
		{
			get { return _Breite; }
			set { 
				_Breite = value; 
                if (PropertyChanged != null)
                {
                    // breite has been changed, and so flaeche and umfang have changed too
                    PropertyChanged(this, new PropertyChangedEventArgs("Breite"));
                    PropertyChanged(this, new PropertyChangedEventArgs("Flaeche"));
                    PropertyChanged(this, new PropertyChangedEventArgs("Umfang"));
                }
            }
		}

		private string _Farbe;

        public string Farbe
		{
			get { return _Farbe; }
            set
            {
                _Farbe = value;
                if (PropertyChanged != null)
                {
                    PropertyChanged(this, new PropertyChangedEventArgs("Farbe"));
                }
            }
		}

        

        private String _SpruchDesTages;
        public String SpruchDesTages
        {
            get { return _SpruchDesTages; }
            set
            {
                _SpruchDesTages = value;
                if (PropertyChanged != null)
                {
                    PropertyChanged(this, new PropertyChangedEventArgs("SpruchDesTages"));
                }

            }

        }




        public Rechteck(int Laenge, int Breite, string Farbe) 
        {
            this.Laenge = Laenge;
            this.Breite = Breite;
            this.Farbe = Farbe;
        }

		public int Flaeche { get { return Laenge * Breite; } }
		public int Umfang { get { return 2 * (Laenge + Breite); } }

        

        public event PropertyChangedEventHandler PropertyChanged;



    }
}
