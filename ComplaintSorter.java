public class ComplaintSorter {

    // Bubble sort: highest priority complaints appear first.
    public static void sortByPriority(Complaint[] complaints) {
        for (int i = 0; i < complaints.length - 1; i++) {
            for (int j = 0; j < complaints.length - 1 - i; j++) {

                if (complaints[j].getPriority() <
                    complaints[j + 1].getPriority()) {

                    Complaint temporary = complaints[j];
                    complaints[j] = complaints[j + 1];
                    complaints[j + 1] = temporary;
                }
            }
        }
    }
}
