class Solution {
public:
    bool isPrefixString(string s, vector<string>& words) {
        string r;
        for (const string& w : words) {
            r += w;
            if (r.length() > s.length()) {
                return false;
            }
            if (r.length() == s.length()) {
                return r == s;
            }
        }
        return false;
        
    }
};