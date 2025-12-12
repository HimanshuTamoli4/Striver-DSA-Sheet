class 03remove_all_occurrences_of_substring {
    public String removeOccurrences(String s, String part) {
                StringBuilder sb = new StringBuilder(s);
        int idx = sb.indexOf(part);

        while (idx != -1) {
            sb.delete(idx, idx + part.length());
            idx = sb.indexOf(part);
        }
        return sb.toString();
    }
}