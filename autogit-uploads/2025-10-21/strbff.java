class strbff {
    public static void main(String[] args) {
        
        StringBuffer st = new StringBuffer("hiii");

                st.append(" sir");
        System.out.println(" String after appending: " + st);

      
        st.insert(5, ",");
        System.out.println("String after inserting: " + st);

        
        st.insert(6, ' ');
        System.out.println("After inserting a single character: " + st);
    }
}