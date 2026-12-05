#include
#include // for usleep
using namespace std;
int main() {
string lyrics[] = {
"Kalapastangan ang 'di ka ibigin",
"Kalokohan ang 'di ka isipin",
"Kung ang mundo ay biglang gugunawin",
"Ikaw ang una kong hahanapin"
};
int size = sizeof(lyrics) / sizeof(lyrics[0]);
for (int i = 0; i < size; i++) {
for (int j = 0; j < lyrics[i].length(); j++) {
cout << lyrics[i][j] << flush;
usleep(50000);
}
cout << endl;
usleep(500000);
}
return 0;
}
