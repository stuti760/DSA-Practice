class Solution {
public:
  void findlps(vector<int> &lps,string s){
    int pre=0,suf=1;
    while(suf<s.size()){
        if(s[pre]==s[suf]){
            lps[suf]=pre+1;
            pre++;
            suf++;
        }
        else{
              if(pre>0){
            pre=lps[pre-1];
        }
        else {
            lps[suf]=0;
            suf++;
        }
        }
      

    }
  }
    int kmp(string s1, string s2){
        vector<int> lps(s2.size(),0);
        findlps(lps,s2);
        int first=0,second=0;
        while(first<s1.size() && second<s2.size()){
            if(s1[first]==s2[second]){
                first++;
                second++;
            }
            else{
                if(second>0){
                    second=lps[second-1];
                }
                else first++;
            }
        }
        if(second==s2.size()) return 1;

        return -1;
    }
    int repeatedStringMatch(string a, string b) {
        // if(a.size()==b.size()) return 1;
        int repeat=1;
        string temp=a;
        while(temp.size()<b.size()){
            temp+=a;
            repeat++;
        }
        if(kmp(temp,b)==1) return repeat;

        if(kmp(temp+a,b)==1) return repeat+1;

        return -1;
    }
};