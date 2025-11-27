{
  description = "A flake for building 7-Zip";

  inputs = {
    nixpkgs.url = "github:NixOS/nixpkgs/nixos-unstable";

    sevenZip = {
      url = "github:rikyoz/7-Zip/a72d1324e7e118f2a46bebf4fa56944698b73494";
      flake = false;
    };
  };

  outputs =
    {
      self,
      sevenZip,
      nixpkgs,
    }:
    let
      supportedSystems = [
        "x86_64-linux"
        "aarch64-linux"
        "x86_64-darwin"
        "aarch64-darwin"
      ];
      forEachSupportedSystem =
        f:
        nixpkgs.lib.genAttrs supportedSystems (
          system:
          f {
            pkgs = import nixpkgs {
              inherit system;
            };
          }
        );
    in
    {
      devShells = forEachSupportedSystem (
        { pkgs }:
        {
          default = pkgs.mkShell {
            buildInputs = with pkgs; [
              gcc
              gnumake
              nasm
            ];
          };
        }
      );

      packages = forEachSupportedSystem (
        { pkgs }:
        let
          version = "25.01";
        in
        {
          default = pkgs.stdenv.mkDerivation {
            pname = "7-zip";
            inherit version;
            src = sevenZip;

            buildInputs = with pkgs; [
              gcc
              gnumake
              nasm
            ];

            buildPhase = ''
              cd CPP/7zip/Bundles/Format7zF
              make -f makefile.gcc IS_X64=1
            '';

            installPhase = ''
              mkdir -p $out/lib
              ls -la
              cp _o/7z.so $out/lib/lib7z.so
            '';
          };
        }
      );
    };
}
