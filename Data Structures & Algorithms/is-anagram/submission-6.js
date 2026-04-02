class Solution {
    /**
     * @param {string} s
     * @param {string} t
     * @return {boolean}
     */
    isAnagram(s, t) {
        if(s.length != t.length) return false;
        const count = {}
        for(let i=0; i<s.length;i++) {
            const a = s[i];
            const b = t[i];
            if(!a || !b) continue;

            count[a] = (count[a] || 0) + 1;
            count[b] = (count[b] || 0) - 1;
        }
        for(const key in count) {
            if(count[key] !== 0) return false;
        }
        return true;
    }
}
