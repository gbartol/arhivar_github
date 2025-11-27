{
  description = "Development environment for project Arhivar";

  inputs = {
    nixpkgs.url = "github:NixOS/nixpkgs/nixos-unstable";
    bit7z.url = "path:deps/bit7z";
    sevenZip.url = "path:deps/7zip";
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

      pkgs = nixpkgs.legacyPackages.${system};

      # JavaFX native library path
      javafxLibPath = pkgs.lib.makeLibraryPath [
        pkgs.xorg.libXxf86vm
        pkgs.xorg.libX11
        pkgs.xorg.libXext
        pkgs.xorg.libXrender
        pkgs.xorg.libXtst
        pkgs.xorg.libXi
        pkgs.glib
        pkgs.gtk3
        pkgs.cairo
        pkgs.pango
        pkgs.gdk-pixbuf
        pkgs.atk
	pkgs.libGL
	pkgs.libGLU
      ];
    in
    {
      devShells.${system}.default = pkgs.mkShell {
        name = "arhivar-env";

        buildInputs = [
          # C++ compiler
          pkgs.clang

          # Tools for the Clang compiler
          pkgs.clang-tools

          # Build system generator
          pkgs.cmake
          pkgs.gradle_9

          # Java runtime
          pkgs.jdk25

          # The GNU Debugger
          pkgs.gdb

          # A tool to help find installed libraries during compilation
          pkgs.pkg-config

          # The Boost C++ libraries
          pkgs.boost

          # The Fast Light Toolkit (FLTK) GUI library
          pkgs.fltk

          # C++ JSON library
          pkgs.nlohmann_json

          # Python with some packages
          (pkgs.python313.withPackages (
            ps: with ps; [
              fastapi
              pydantic
            ]
          ))

          # Language Server for CMake
          pkgs.cmake-language-server

          # Python LS and linter
          pkgs.basedpyright
          pkgs.ruff

          # Java LS
          pkgs.jdt-language-server

          # Bit7Z C++ library
          bit7z.packages.${system}.default

          # 7Zip C++ library
          sevenZip.packages.${system}.default

 	  # JavaFX native dependencies
          pkgs.xorg.libXxf86vm
          pkgs.xorg.libX11
          pkgs.xorg.libXext
          pkgs.xorg.libXrender
          pkgs.xorg.libXtst
          pkgs.xorg.libXi
          pkgs.glib
          pkgs.gtk3
          pkgs.cairo
          pkgs.pango
          pkgs.gdk-pixbuf
          pkgs.atk
	  pkgs.libGL
	  pkgs.libGLU
        ];

	# Set LD_LIBRARY_PATH for JavaFX native libraries
        LD_LIBRARY_PATH = javafxLibPath;

        shellHook = ''
          # export SEVENZIP_PATH="${sevenZip.packages.${system}.default}"
        '';
      };
    };
}
