public class HashtagExtractor {
    public static String[] extractHashtags(String post) {
        if(post == null || post.isEmpty()) {
            return new String[]{};
        }

        int postLength = post.length();
        String[] tempHashtags = new String[postLength];
        int tagCounter = 0;
        int currChar = 0;

        while(currChar < postLength) {
            if(post.charAt(currChar) == '#') {
                int tagStart = currChar + 1;
                int tagEnd;
                tagEnd = tagStart;

                while (tagEnd < postLength && Character.isLetterOrDigit(post.charAt(tagEnd))) {
                    tagEnd++;
                }

                currChar = tagEnd;
                if(tagStart == tagEnd){
                    continue;
                }
                String tag = post.substring(tagStart, tagEnd).toLowerCase();
                boolean seen = false;

                for (int i = 0; i < tagCounter; i++) {
                    if (tempHashtags[i].equals(tag)) {
                        seen = true;
                        break;
                    }
                }

                if(!seen) {
                    tempHashtags[tagCounter] = tag;
                    tagCounter++;
                }
            }else{
                currChar++;
            }
        }
        String[] hashtags = new String[tagCounter];
        System.arraycopy(tempHashtags, 0, hashtags, 0, tagCounter);

        return hashtags;
    }
}

