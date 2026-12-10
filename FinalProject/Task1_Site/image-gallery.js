(function () {
  var imagePaths = [
    "work/images/fern-the-fox.jpg",
    "work/images/hero-playroom.jpg",
    "work/images/little-inventors.jpg",
    "work/images/moonlight-storybook.jpg",
    "work/images/pocket-puzzle.jpg",
    "work/images/rainbow-stacker.jpg",
    "work/images/woodland-blocks.jpg"
  ];

  var gallery = document.querySelector("[data-image-gallery]");
  var framework = gallery.getAttribute("data-framework");
  var layoutClasses = {
    tailwind: "grid grid-cols-1 gap-4 sm:grid-cols-2 lg:grid-cols-3",
    bootstrap: "row g-3",
    w3css: "w3-row-padding w3-margin-top"
  };
  var columnClasses = {
    tailwind: "",
    bootstrap: "col-12 col-sm-6 col-lg-4",
    w3css: "w3-col s12 m6 l4 w3-margin-bottom"
  };

  if (!layoutClasses[framework]) {
    throw new Error("Unsupported image gallery framework: " + framework);
  }

  gallery.className = layoutClasses[framework];

  imagePaths.forEach(function (path) {
    var fileName = path.split("/").pop();
    var groupName = path.split("/")[0];
    var column = document.createElement("div");
    var figure = document.createElement("figure");
    var image = document.createElement("img");
    var caption = document.createElement("figcaption");

    column.className = columnClasses[framework];
    figure.className = framework === "tailwind"
      ? "h-full overflow-hidden rounded-lg bg-white p-3 shadow"
      : framework === "bootstrap"
        ? "card h-100 p-2"
        : "w3-card-4 w3-white w3-padding";
    image.src = "images/examples/" + path;
    image.alt = fileName.replace(/\.[^.]+$/, "").replace(/[_-]+/g, " ");
    image.loading = "lazy";
    image.decoding = "async";
    image.style.width = "100%";
    image.style.height = "12rem";
    image.style.objectFit = "contain";
    caption.textContent = groupName + " / " + fileName;

    if (framework === "tailwind") {
      image.className = "w-full rounded object-contain";
      caption.className = "mt-2 text-sm text-gray-600";
    } else if (framework === "bootstrap") {
      image.className = "card-img-top img-fluid";
      caption.className = "card-body small text-center text-muted";
    } else {
      image.className = "w3-image";
      caption.className = "w3-small w3-center w3-padding";
    }

    figure.appendChild(image);
    figure.appendChild(caption);
    column.appendChild(figure);
    gallery.appendChild(column);
  });
})();
