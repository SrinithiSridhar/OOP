#include <iostream>
#include <string>
using namespace std;

class Playlist {
private:
    string name;
    int songCount;

public:
    // Parameterized constructor
    Playlist(string name, int songCount) {
        this->name = name;
        this->songCount = songCount;
    }

    // Copy constructor
    Playlist(const Playlist &p) {
        name = p.name;
        songCount = p.songCount;
    }

    void display() {
        cout << "Playlist: " << name
             << ", Songs: " << songCount << endl;
    }
};

int main() {

    Playlist original("Chill Hits", 12);

    // Copy constructor is called
    Playlist copy(original);

    copy = Playlist("Chill Hits", 15); // modify copy

    original.display(); // unchanged
    copy.display();     // changed

    return 0;
}
