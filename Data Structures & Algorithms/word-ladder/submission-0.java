class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
       if(!wordList.contains(endWord)){
        return 0;
       } 
       Queue<String> queue=new LinkedList<>();
       Set<String> visited=new HashSet<>();
       queue.offer(beginWord);
       visited.add(beginWord);
       int count=1;
       while(!queue.isEmpty()){
        int size=queue.size();
        for(int k=0;k<size;k++){
            String word=queue.poll();if(word.equals(endWord)){
                return count;
            }
            for(int i=0;i<word.length();i++){
                char[] arr=word.toCharArray();
                char original=arr[i];
                for(char ch='a';ch<='z';ch++){
                    if(ch==original){
                        continue;
                    }
                    arr[i]=ch;
                    String newWord=new String(arr);
                    if(wordList.contains(newWord) && !visited.contains(newWord)){
                        queue.offer(newWord);
                        visited.add(newWord);
                    }
                }
            }
        }
        count++;
       }
       return 0; 
    }
}
