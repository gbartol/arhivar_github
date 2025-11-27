{
  description = "A flake for building bit7z";

  inputs = {
    nixpkgs.url = "github:NixOS/nixpkgs/nixos-unstable";
    bit7z = {
      url = "github:rikyoz/bit7z";
      flake = false;
    };
    sevenZip = {
      url = "github:rikyoz/7-Zip/a72d1324e7e118f2a46bebf4fa56944698b73494";
      flake = false;
    };
  };

  outputs =
    {
      self,
      nixpkgs,
      bit7z,
      sevenZip,
    }:
    let
      system = "x86_64-linux";
      pkgs = import nixpkgs {
        inherit system;
      };
      cpm = pkgs.fetchurl {
        url = "https://github.com/cpm-cmake/CPM.cmake/releases/download/v0.40.2/CPM.cmake";
        sha256 = "0pc35p5aa4j822vx64536hm4p1nwchlxf7kq4b73hrc10cnc7kf8";
      };
    in
    {
      packages.${system}.default = pkgs.stdenv.mkDerivation {
        name = "bit7z";
        src = bit7z;

        buildInputs = [
          pkgs.cmake
          pkgs.git
          pkgs.ninja
        ];

        postPatch = ''
          echo "include(${cpm})" > cmake/Dependencies.cmake
        '';

        cmakeFlags = [
          "-DCMAKE_BUILD_TYPE=Release"
          "-DBIT7Z_CUSTOM_7ZIP_PATH=${sevenZip}"
          "-DCPM_DOWNLOAD_LOCATION=${cpm}"
        ];

        NIX_CFLAGS_COMPILE = "-I${sevenZip}/CPP";

        buildPhase = ''
          cd $NIX_BUILD_TOP/source
          rm -rf build
          mkdir -p build
          cd build
          cmake .. -G Ninja
          ninja
        '';

        installPhase = ''
          cd $NIX_BUILD_TOP/source
          mkdir -p $out/lib
          cp lib/x64/libbit7z64.a $out/lib/libbit7z.a
          mkdir -p $out/include
          cp -r include/bit7z $out/include/
        '';
      };
    };
}
