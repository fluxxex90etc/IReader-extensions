listOf("in").map { lang ->
  Extension(
    name = "BacaLightNovel",
    versionCode = 1,
    libVersion = "2",
    lang = lang,
    description = "Baca light novel Jepang, Korea, dan China bahasa Indonesia (bacalightnovel.co)",
    nsfw = false,
    icon = "https://raw.githubusercontent.com/fluxxex90etc/shiawase-novel-repo/repo/icon/ireader-in-bacalightnovel-v2.1.png",
  )
}.also(::register)
