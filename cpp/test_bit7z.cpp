
#include <iostream>
#include <fstream>
#include <vector>
#include <string>
#include <stdexcept>

#include "bit7z/bitfilecompressor.hpp"
#include "bit7z/bitfileextractor.hpp"
#include "bit7z/bitexception.hpp"
#include "bit7z/bit7zlibrary.hpp"


int main() {
    try {
        // Create a dummy file to compress
        std::ofstream("test_file.txt") << "This is a test file for bit7z.";

        // Compress the file
        bit7z::Bit7zLibrary lib("lib7z.so");
        bit7z::BitFileCompressor compressor(lib, bit7z::BitFormat::SevenZip);
        compressor.compress({"test_file.txt"}, "test_archive.7z");
        std::cout << "Successfully compressed test_file.txt to test_archive.7z" << std::endl;

        // Extract the file
        bit7z::BitFileExtractor extractor(lib, bit7z::BitFormat::SevenZip);
        extractor.extract("test_archive.7z", "extracted_files");
        std::cout << "Successfully extracted test_archive.7z to extracted_files/" << std::endl;

        // Verify the extracted file
        std::ifstream extracted_file("extracted_files/test_file.txt");
        std::string content((std::istreambuf_iterator<char>(extracted_file)),
                               (std::istreambuf_iterator<char>()));

        if (content == "This is a test file for bit7z.") {
            std::cout << "File content verification successful." << std::endl;
        } else {
            std::cerr << "File content verification failed." << std::endl;
        }

    } catch (const bit7z::BitException& ex) {
        std::cerr << "Error: " << ex.what() << std::endl;
        return 1;
    }

    return 0;
}
