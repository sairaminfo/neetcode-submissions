class Solution {
    public String minWindow(String s, String t) {
        if(s.length()<t.length()){
            return "";
        }
        HashMap<Character,Integer> tMap=new HashMap<>();
        HashMap<Character,Integer> sMap=new HashMap<>();

        for(int currentIndex=0;currentIndex<t.length();currentIndex++){
            Character currentChar=t.charAt(currentIndex);
            tMap.put(currentChar,tMap.getOrDefault(currentChar,0)+1);
        }
        int currentCount=0;
        int actualCount=t.length();
        int currentStart=0,currentEnd=0;
        String currentWindow="";
        int currentWindowLen=Integer.MAX_VALUE;
        int windowStart=0,windowEnd=0;
        while(currentEnd<s.length())
        {
            Character currentChar=s.charAt(currentEnd);
            if(tMap.get(currentChar)!=null){
                if(sMap.get(currentChar)==null || (sMap.get(currentChar)!=null && sMap.get(currentChar)<tMap.get(currentChar))){
                    currentCount++;
                }
                sMap.put(currentChar,sMap.getOrDefault(currentChar,0)+1);

            } 

            if(currentCount==actualCount){
                while(true){
                    currentChar=s.charAt(currentStart);
                    if(tMap.get(currentChar)==null){
                        currentStart++;
                    }else if(sMap.get(currentChar)>tMap.get(currentChar)){
                        sMap.put(currentChar,sMap.get(currentChar)-1);
                        currentStart++;
                    }else if(sMap.get(currentChar).equals(tMap.get(currentChar))){
                        System.out.println(s.charAt(currentEnd)+" "+currentStart+" "+currentEnd);
                        currentCount--;
                        sMap.put(currentChar,sMap.get(currentChar)-1);
                        if(currentWindowLen>(currentEnd-currentStart+1)){
                            windowStart=currentStart;
                            windowEnd=currentEnd;
                            currentWindowLen=currentEnd-currentStart+1;
                        }
                        currentStart++;
                        break;
                    }
                }
            }
            currentEnd++;
        }
        return (currentWindowLen==Integer.MAX_VALUE)?"":s.substring(windowStart,windowEnd+1);
    }
}
