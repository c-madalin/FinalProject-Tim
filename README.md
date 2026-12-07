# TIM Final Project – Group 9

```
FinalProject/
├── Task1_Site/      index.html, postcard.html (Bootstrap+SCSS), 3 demo-uri
├── Task2_Santa/     santa.html (3 butoane W3.CSS, audio, GIF-uri, Image Map)
├── Docs_UX_UI/      raport UX/UI (de scris)
└── Group9_PPT/      prezentare Beamer (de facut)
```

## Cine a facut ce

| Membru | Contributii |
|---|---|
| Madalin Cazan | Main site, audio control, Santa buttons and audio logic |
| Alex Florea | Postcard (Bootstrap + SCSS), UX analysis, Image Map |
| Costin Ghiujan | Images, GIMP animations, final report |

## Ce lipseste (fisiere pe care trebuie sa le adaugi tu / echipa)

| Fisier | Cine | Observatii |
|---|---|---|
| `Task1_Site/audio/background.mp3` | Madalin | orice melodie de fundal |
| `Task2_Santa/audio/song1.mp3`, `song2.mp3`, `song3.mp3` | Madalin | 3 colinde diferite |
| `Task2_Santa/img/tree.gif` | Costin Ghiujan | brad cu luminite, animat din layere GIMP |
| `Task2_Santa/img/sleigh.gif` | Costin Ghiujan | Mos Craciun + reni (+ fulgi) |
| `.xcf` din GIMP | Costin Ghiujan | pune-le in arhiva ca dovada |

`img/santa_map.svg` e doar un placeholder pentru Image Map – poate fi inlocuit cu o poza reala
(ajusteaza atunci `coords` din `<area>`).

## Rulare
Deschide `Task1_Site/index.html` in browser (merge direct, fara server).
Demo-urile Tailwind/Bootstrap/W3.CSS folosesc CDN -> au nevoie de internet.

SCSS (optional, `postcard.css` e deja generat):
```
sass Task1_Site/css/postcard.scss Task1_Site/css/postcard.css
```
