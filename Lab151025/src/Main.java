class Main {
    public static void main(String[] args){
        int data[] = {4, 7, 1, 56, 78, 23, 5, 69, 85, 90, 45, 81, 10};
        int copy[] = new int[data.length];
        for (int i = 0; i < data.length ; i++){
            int rank = 0;
            for (int j = 0; j < data.length; j++)
                if (data[j] < data[i]) rank++;
            copy[rank] = data[i];
        }
        for (int i = 0; i< copy.length; i++)
            System.out.print(copy[i] + " ");
        System.out.println();
    }
}