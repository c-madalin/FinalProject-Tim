# TIM Final Project – Group 9

This project compares Bootstrap, Tailwind CSS, and W3.CSS through a small interactive website.

## Project Structure

```text
FinalProject/
├── Task1_Site/      Main website, framework demos, and postcard
├── Task2_Santa/     Interactive Santa page, GIFs, audio, and Image Map
├── Docs_UX_UI/      UX/UI report
└── Group9_PPT/      Beamer presentation
```

## Team Contributions

| Member | Contributions |
|---|---|
| Mădălin Cazan | Main site, Tailwind demo, background audio, Santa controls and audio logic |
| Alex Florea | Bootstrap postcard, SCSS, UX analysis, and Santa Image Map |
| Costin Ghiujan | W3.CSS demo, GIMP images and animations, and final report |

## Run the Project

Open `FinalProject/Task1_Site/index.html` directly in a browser.

The Bootstrap, Tailwind, and W3.CSS demo pages use CDN resources, so an internet connection is required for them.

## Main Features

- Responsive main website and three CSS framework demos
- Personalized holiday postcard using Bootstrap and SCSS
- Animated Santa, Snowman, and Christmas Tree scenes
- Three MP3 tracks and a clickable Santa village Image Map
- GIMP GIF animations and XCF source files

## Optional: Compile SCSS

`postcard.css` is already generated. To regenerate it:

```powershell
sass FinalProject/Task1_Site/css/postcard.scss FinalProject/Task1_Site/css/postcard.css
```
