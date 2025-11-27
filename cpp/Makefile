CXX = g++
CXXFLAGS = -std=c++23

all: hello boost_test test_bit7z

hello:
	$(CXX) $(CXXFLAGS) main.cpp -o hello

boost_test:
	$(CXX) $(CXXFLAGS) boost_test.cpp -o boost_test

test_bit7z: test_bit7z.cpp
	$(CXX) $(CXXFLAGS) test_bit7z.cpp -lbit7z -o test_bit7z

run_test_bit7z:
	./test_bit7z

clean:
	rm -f hello boost_test test_bit7z test_file.txt test_archive.7z
	rm -rf extracted_files
