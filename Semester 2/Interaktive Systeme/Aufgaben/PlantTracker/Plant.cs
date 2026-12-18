using System;
using System.ComponentModel;

namespace PlantTracker
{
    internal class Plant : INotifyPropertyChanged
    {
// Properties for the plant's name, watering interval, and last watered date
        private string name = "Neue Pflanze";
        private int intervalDays = 7; // default value
        private DateTime lastWatered = DateTime.Today;

        // Implement INotifyPropertyChanged to notify the UI when properties change
        public event PropertyChangedEventHandler PropertyChanged;

        // Helper method to raise the PropertyChanged event
        private void Notify(string propertyName)
        {
            PropertyChanged?.Invoke(this, new PropertyChangedEventArgs(propertyName));
        }


// Public properties with getters and setters that notify the UI when changed

        public string Name { 
            get { return name; }
            set
            {
                name = value;
                Notify("Name");
            }
        }

        public int IntervalDays { 
            get { return intervalDays; }
            set
            {
                intervalDays = value;
                Notify("IntervalDays");
                Notify("NextWatering");
                Notify("IsThirsty");
            }
        }

        public DateTime LastWatered { 
            get { return lastWatered; }
            set
            {
                lastWatered = value;
                Notify("LastWatered");
                Notify("NextWatering");
                Notify("IsThirsty");
            }
        }
        

// Calculated properties that depend on LastWatered and IntervalDays

        public DateTime NextWatering
        {
            get { return LastWatered.AddDays(IntervalDays); }
        }

        public bool IsThirsty
        {
            get { return DateTime.Today >= NextWatering; }
        }


    }
}
