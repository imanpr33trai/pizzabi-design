package com.example.data

import com.example.R
import com.example.model.CuratedCollection
import com.example.model.DeliveryAddress
import com.example.model.DietaryBadge
import com.example.model.ExtraTopping
import com.example.model.HearthPerkItem
import com.example.model.HearthRewardItem
import com.example.model.LoyaltyActivityItem
import com.example.model.MenuCategory
import com.example.model.MenuItem
import com.example.model.OrderSummaryItem
import com.example.model.OrderTimelineStep
import com.example.model.PairingItem
import com.example.model.TrackedOrder
import com.example.model.VaultCardItem
import com.example.model.VaultUpiItem

object PizzabiCatalog {
  const val LOGO_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrDhSCvRV3K8p2zAxrWdJyYZcImODKRtWlMMCzm61CWFpQTg5a3Q_EmKZBNIQrGpxzfSeYrPuFyfLx7eNwjVrBQ8VHf1hddHvk4OzTAhZsazdOfQKtA7oxWk6sojYwrByrNYKaBwDEdrbZj2nXXUptkoAMglrmSvt7WATfZmMpLxd5z9a4dEiN-Hlgw6QdEyBrlrpFv3aQS3T9CjL5aGlHscW3mmK1HZ_rA0nNHpoeud"

  const val PROFILE_AVATAR_URL =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuAXWGS-nlRAzhRBhZWC8ZW1Yn_1mr56DqH8-OfSKutunNMcJxZ6kRNiP0-oEJuev4C4Lcb3pOlP9kDhzTyIwMly0LymvXmOe-hViThTLhbivJDzpV5JSwjlJF6h8rgDzZ_8CbmOY-cXuqi50NaCktCmGz2v7MdqjVNKqYmQGFxBJRGSzn7nRUVYtxgo1wMjIu-XaVreZgRkgoAWdAxZB7-zIjDQZyRz9lJL_QfRZrs"

  const val MARGHERITA_URL =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuB5dH_g7t4_oxQrdV-s6QvDI0oKx7lWLU5xZQvrGSLDjfHSKxGKdh39H3MJvBORE7DxG5au8_7j_BeuSlQEcyTOOaxG2E_1gI6VPFQH5ylrw41EkjGjo0W8l6uOxYjgMcsK1Y1ItLvsOpqAKcUrK9NMdrr9puEk-Qz5Buh_MYWXLqrXCdzFfI8LWBSxbQEvChW5sIxhm4TdIgVxUT15JljIensmr5GnnDaymkYYQ9U"

  const val PEPPERONI_URL =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuCupLOQo9W0hn93u2_eNy537DPzyyNSYRyb-WLjpbutcIjtguIKKI6uhhuSKFhf4L7tTOgjS7F5m1WWqZYvoL5JcxCkA90DenVJ6f2x1c1HBGnwhDXOz36a4JkMofC-NwMQnAcdMx7gTno6S_xKbzSNN7WLoLW-dkhogdzBbVJb2AbE8wMBw_pJ38FQ_b3VVPIUYvlenkV9-C7hhvTb7gJRm5lcZGXLzTIybfH2YV8"

  const val TRUFFLE_URL =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuA5KB6TVf-cTpgZzgy-zgxAIo7h4-WpS0L5B-muLjQAHwFakDnfpaBam75gBVFyBrtXRFQsINVTPn5anBuuA_q-zAGH7oTUUani5YmtH9c3IlH3JFjFvDosOhX6gedEuGWUeRLqwVfF9LEwCJFi0ecE_9nAOLaD4dvFRexzJKNUHrwP4cxVxfSEzC3nIaEwfINBtW7ZsFj0A1_ZxzVMxjKuui6KSre9GIyKgbDqAoQ"

  const val GARLIC_KNOTS_URL =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuAxwYk6V60BFvj0fMrIm_GQV2XT-vb_vWbt_UBmwQxOIwO0QtvficgJoSNz8XtCwLouIkf0BVSEqDjkpj9yyl9mLUKfVRnEcuBfxVAdrJsNhmUON577x5M_qdwY7IlaicH0MSTsRUlo5Alzij7YaacxxXBrgXAiKwDewAzLd0Uw2nBHZMoRyn8OgHfmadSxd86_6mmmG9VpDbdqY631wMFdF6zZ5Lebzys228hj5sc"

  const val OVEN_LIVE_URL =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuDK4V0lIWzNlojuBI9Iz4UD9Rkf-W5ULGl-NqjDk3QvlwoAxqENWU0FgPRqYTF1_txXjWCbX8nLXJUg-sB6tOPVg7Ae68vsxM_apD-jvZw6oSgFkxZTLpVDvQ2vsA8sYM8VYa2lWjP7OFa1a3Wvp_LOvXWKuS1b1w6xGUBxDBDPYuXcoY4GTgzIsFgP98J-MPa_tY5eslIKQemiwUXIW1FTiFWbDLo-KCcspqR5Xrc"

  const val COURIER_MARCO_URL =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuCmbkHsaYgmPVxhsdqZYuLgZhRhq_v6OwS3pGKf1whMvk9DBbk33o5JKEjh6r1L-Q2V1fAMS48vJbtbHbrkMjqZisV08KClvFekU_a7ZjKoMzUupfqc-PMAUlBcRlRU7T9UkKDzKYtiir2-UXk5c-CIpAJdstVY6c7k80moG-LRvJ9S0EzNhvDQv0jYVkHuebNZXiEpeHnam7S0XbmsnzWEpHWVFJXW8pXxE4nqIHs"

  const val DELIVERY_MAP_URL =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuDSb7BB4guVWtWtg_or9tAmPjz6ehRPEz5wx4jc7E73ML3lKwf2ktoSPMIdNR_se2bReOAbIXhbg20KwOALTJDBk5JOK_Ixe2BBVH8QD8Vyqzap-4VTxejLfzHZaU9mLbmGslWY1DPH5K2uEsLi2pZOROXkGfkcCfE69xz0Z57IXDu-fgDP9cG26DZmD26iOPSyjMrOGUnhQBPoQsQGK1VPXRN-eNiJiLy9yX5-PuA"

  const val HEARTH_CRAFT_URL =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuDn4fLsvwZbXS3Wk2UcZp0W4nf7qn3__sbstzheUYIpF2LYVsnqeZFgSrtriIjx21nzD94Z9SwLpslhZmIl6foYJW_eplavvYWz3lsOsQLWehneYlZallX_Ey3nKCr7cyYkwNQ_jxToMItDUB2nTPKEe6ipLo7qbw6aPtGINfxISyJ42upzT4EwQ9pqm2pPmjOGgK8TfvAcJ_BmeZoErikxnPE3-LyFks1gPTFVk8M"

  const val ROMANA_CRISPY_URL =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuAnvn2K6Tv7AOzVMhlfOQQh3kCegBps4THEKKT41Ar91xPlGeCz3DmaXnG3M_rejYoRP2sZ1YQXcqnsDi66wn358_irPx6nyxT2RQHwAGSJpTe6_h8ZHooBZSvor4HXLqspgSYawxiTs9ectixoBq5gqYukmHlvbMChnLUWqVwrRxFZD4yry7lc_yOFc_QZ0JXtW0WHcu4azFaTi18IR16xu-pQJcstTORH7fJLWOk"

  const val CALZONE_URL =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuACrNLsxC1OAXE-6m5i-6yrKgyi_ZVAy1VrNWILAfhy5Lw6C-a6IYbBP_Llnp949m53NbyKPuGqE317-ls0lbIaqSEwiwA-JUTuZ0eBxsWlQzcXM0Waq5hcxcw8Ydi-SnVXvSY7W2bQMcWFk90l_5Its72QQiuYqiu_Icwgl35c0F7opDhKc6dNY5PK4S6hk0DI5bOfxarCDFZY9tVFH0yzyWFlfm4oxnGad8D6TFo"

  const val FRESH_SALAD_URL =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuBDtg7Y2SxwQBplkOOnojq2PnSSjVXNd6Vsu-RpzBqxkEQnLdjjbaZRbRMjwMkM89suRBOMO38GTO_uNqhWbN6euwV7yUUHB9MmUL-T__pkIUiD44dTbV6Yf7pGLApVX8JdZFW0LkXHsd42RIjFgQJDaBgAa-rm-0KbJ5_yd7CTeEVanJ95Tp9G-j-7f79qJ2x6zaoi7S-UE8f9U2Moqzn90AiLgZncfnl6D1jTe-Q"

  const val TIRAMISU_URL =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuCMg8V6uxVft5kxcPWQOSPplYSqReIDtrpKFhCaAd-Y2hvaWluyD_8Biujs6Q8JUu5aE26z-_NeeCZZA_nxdRuQLky_yTq9ve8icLR8f5mz1qDlomOeIxDHPGVm917Okwc6nWtBeYW0KfluzPSUlqYJ72dH3_Q9PqcEs3089nVeyAEDfE-pbLR-RDJzbudrTs06Clkpkl-cv2GUNCP2q_FunDTBeg5HvD7vuV4f9bM"

  const val DOLCI_DRINKS_URL =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuBLSy8JCYr79lU8K7FDzatW_E69G4fsSirZOnUpZKXoyUKsBf_xlOGcIofck0fgn-qPw2FIuEt0tuHmyFjTpGtDetjpCIxS0DNlv7a_Ver1upab6ZdbSC7q8AUNoYIvEWBSgw_tE3Kvd48zBAoI45YOJN0qB-0cFlj1gGN-2frlPB5MFS2HX2BTnS4YRGHrpz1N0iFCX5XXQRRilGHGVw5WyLAcdpZK_H4h15-wRBI"

  const val COURIER_MARCO_DOSSIER_URL =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuCeep0_276-izzlJe7kmsYv2OvJWhzwF6WJ9Rd4yQ0f75YCPo42udtf07JOSAfodDJRZgfx15quEV2L-FQ3RdfuRUKzoAv050GzTI8K-6krB5OADmrn_PxPgov3Sujqq_5aeK07WCYphOboNi1Y7-JtM0GfTNoKNDLEzeIM4VUoUSthB7jFgBkCSwhxbgb1qgd3eyFGKdyJUr72dA_K5hKHLdU0cnbUV_sFLmt-i6Y"

  const val HEARTH_CAM_PREVIEW_URL =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuAPVK5JyE-Itrq_pNsItLXEm_QU1frKCzZf7lvRUa76F5_X9_DmJUdxCxHLSH4J-wyZubEK56RQPbB_yioaT3-EEyQVcMDVr6jZ0-A_DyjHkMdp0slFkRlMbpvBUTT0Z9qwtRjpPTt7ymKIvd3svNh9tomUZptoTqOjmqkQxf-8JAiKmrjZmjtf5b4sc-T3C5gec1Y19grmeeNIFqrFopHUHCzC4g6PrMW2YOL-Uys"

  const val EVOO_REWARD_URL =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuCH8KGWnIujAiveXaq1RSDIaB8CLU8S6XN2iwVY3YOUsCpgqCexpLC0WqLcVn5TOUYwUucKr9ICNfppmSprTEH9MMOlTtt5yDL0rpDWpkRvVwVhCx7WpAbh8F1mI_Ek6VHZHoBE8HotSOoRtUET37DF9j9B4pbtSy-It7PpZgPYArYrU1e0L9lLJl9P12Ur5lTrJ9EVaj24q3Qo38tZnaLc_5StIhtUykqWuPci-HA"

  const val DIAVOLA_ORDER_URL =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuCWMyT_JBZsjSRMLY7zpCHabFBnyBiKPzMUWz7lBdNQSwTfgTtKzfTUBwNQIiSzlj22TEs_Ld3UfNx82toBPlGnCnj8zGtH-Hd5Mjx7T3fvIZcAS5tUDSeFFXdIiwyVRpVMKDwO2l-fiwoiCEkBtV--UN3AI-NtIzJVuuv32SXsQ0f5Gprglse_NxTdV1_Z_rEdabxkmP5VHKRs0PaEd6gDYtU8GsBF2OgBj2Qxtns"

  const val VERACE_ORDER_URL =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuDPjmqFUAuXlHD702oWtRNUjECCU3tA_8KVhbpf9MrW7CNyens3jeq5kN8r4OcV-k1JI_2yG9OimarROnDgbWN5CIn2HCDfS8WOmBABBDEAuw7irpjEscd2qgbzYxSIlvX1AsZmcw0pm_TmSbHVeV-ZZ0UxeHJ8M1oHIkKEjyBpJvzLhRHdp7REs4z8jLCeTM_VnuVuYLBOM98nlEAe745f5c6zFj_mE3RPYy26Ga4"

  const val DARK_CHECKOUT_PEPPERONI_URL =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuB3qo0aa2U3FRaKDPiH_2aCkcqcblWGPxj-lZ9f_Ww59Ekwg3WnhdnVYFHPmNnO628T4pMlF96paFwjJg61Ra205xW2oy3BATBwUvH9hH-mY9f6WP1NNSgmhZL2G56taAX9PtBoEKyQF6KImBzDUKPcwktTOdbW96By65lbZWsnMWe-xUtVzFt5CNd4kfKGRAGVdbmsUgzzFSMkADbtRUeuomzqcsvrIoEpU7qmnpg"

  const val DARK_CHECKOUT_MARGHERITA_URL =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuBoP4MhydkPlroa8l0BB4VBKCJjbOnTEOZ2d82nmdHmYns_PbXI7vLjM7rJFoxWgUXg_X66ObS19aK2xvFE6e4oKoZ92SSH1sPbgLxEXDm8vq81yg0Fqkov6yRY55qAUE-t0Nj1Rvv8lXNedXjpH_uJvqUsKnuYzWiejqUt25jY5xJZYZ76V34zdd2yAkugvo-gzWmuU6wRoeAF_no12m-btR23NtZ0rbnSCv4jxT0"

  const val DARK_CHECKOUT_KNOTS_URL =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuA8JiEIkNGWFcCxMSGt92siSjHGuFqvgDNyKKaOT6kRWrF9GjO6lFJZ6Qt8MR2cBKnGYo8zYpEznOIx5SoyLqlSooW26eWHjH82LinoIYzJ_n45Vy4jywPBdATpYQ3wGkYB1j-UG70WYU-i59HfsOFhRY4jWtS2FTj9o2SAIt7YuOph7nJYWyWL-LNUgFt80fWagC4LOlr_RP-abghpkKsk-ZdVYjaiGT9PByYbShw"

  const val DARK_ADD_ADDRESS_MAP_URL =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuDxcGw16VinOiU-5-DM6J7D4RodnwX9VnWiIUXagOhmYmiM6WGsqXHExMGU5t6PQDqd7yr-AfoKbk5-iNebPs1jKitlIN5F4qOh5Ey4x_v1zcOc5ypDJep3T7i03D9CxULA0FeElEKg3HSksasrj4TM5YyXDub_6IK9VsBW9GOO1IhzC90FVVnMaI6aQH4E1osaTjpPokZMy3yCHm7fxKe6V-yAEnBuGvYDp96BDHI"

  const val DARK_DELIVERY_DETAILS_MAP_URL =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuBIhDrUc1dfq7pJWd71xDyJ6hNCjDxl3hWdSXyNgtM0wJ0afestC_dviRTA-N2dXSN3_aNamkHpgIofbMu5jsy3Bb34Nhy752EFP1lvewMu5qFp8jLOwgihm118vmPuxFJd7wZWz65wnyDVPtt13e691Rsk1Qf-woLoaxzZuxrervy7S8IYIRyNa_O08sintk2DSTT6fJy5TbPeqhWMnw3B1aW4qRjdBJaQICIQpWk"

  const val DARK_SUCCESS_HEARTH_URL =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuBPUczh9BgJ3AMAz_qTIU66xHonwkmsNEOv-bD1GIoUqtvKLzeGBAqsg5Edl7pW8S1IiqLOim0My_3uGRyPdGJb8qkrveo5DwS2DypODFJ0XPuMttNwUlMDAplU-C-1kYZQu9LbLLe-a4Jw2iNtHbxDr-vH5PKl5437rmXCKpQX-l5xe_YK-_zyJzHj5k78dc7yY9TxmzWqhdsEJmmL2lBkMbhH8939oZkhkcmIMyY"

  const val DARK_EXPIRED_PEPPERONI_URL =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuC1As4d9wEHeU0nwUCfyRmA1M9xwHbQszNkLuThsc5bWmBdfsYD-TM1ZcNOq6_aZJ6QmNLrOgu-vK-BPVLkdPZ6NhR_RC0VXPFawctRBMpFW3Y7HOwpSNDABpPVBspO7mkriU5g2feCq8NSYdMG29v_tOu8m-8Y3HY-bCNiVeCpEz6hSvs8CN9qaJdx6gSptFpK8f_lzgE5oOC-pkdwVgr4Pdk8QwN4pgUDZxZFJVU"

  const val DARK_EXPIRED_MARGHERITA_URL =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuCcQdtbNoaVJUR__JWJOEY5chHfOqcj2KjgtSSCtKFxAHuiqfjyuW9PChxMup4shuMMaNG_n1LXev--Fzqp34SmRaQRmp1_Vz-D109VsgxOJ7bwox4y_3RKavFad6UBmlRI_hVHFKlHRAREV3DMzAe4TyXN4UvrAKKvGnnSe7NnOdn7cbgL12C-d28j3fzpFEl7WnZ3PBjfPeG9l7s1tWtNfFkryJZuFBzYoB0_bH8"

  const val DARK_EXPIRED_KNOTS_URL =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuCFDHevYB76yh0pf0igFyc2SsGWnLE63cYMj6Yi-UYJQwtfWBeiN_tt4UnpOJsQ7cHcwy9NzdjMDaYyhmCkQohsVQpwjVIqi53vdCNobokYof-TWaBn82Z8EsIF0Wn3rwYlXifd8HrAv4AiS7w_Bneikdxq-SLejgmdqQJftP_AbKb2qIxoamZIgiPwq7eucCRAB-TokwMZ2ZnDALgnqsDj4mje6-jm8xqz8SfcNbY"

  // Nocturnal Dark Mode photography from Stitch Dark Mode HTML specs
  const val DARK_PROFILE_HUB_AVATAR_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrAEjng4cjUSnaiSwt3kKY-Y61FJ9xeMJ9LkC4q0zda4PNHYD3LA2nj97OXfVzeWwFZiPKg3-Emzr-DUcrOVYad9vp05S_3eNEouzjOg5wV1QuU6haPhd6CXa-fr27CanwYlWjQXeZXW6kwF52-Q3H0ANyL7I2uO6obCAtaaX7sj8_ubZRUSzYifH7qxsomKY59wd2UlfrV4WTgYbXfI4-esiqegJGKo6GPXm3SEJZz99M_z"

  const val DARK_PERSONAL_INFO_AVATAR_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrDnsIivOU67GizYKQ7HjMLr0IN3jQVgYVzb21q2u9gip-ELxPJn7BX7QU97A0BpO3J4mtsE5xSzhKPgWBy_Dljy1DvOTAbupSmDG66wuYWneR4mFVsO-eRgeSC0K-ApMmvYOH6yixphvdAxDn83rvhSv3sgzvf2WsOzP1wHI7V9I6iSq1cfHXRH52upStQ2UU5IQ22WUXne5B9uWDI6myNUhCYiW8RmqgWatE-2KZKicb349w"

  const val DARK_CATEGORIES_SPOTLIGHT_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrAWDswI77VH4_VE6iuYwvo9YT5iBdgP_wHDLSeeqz-Yz4wIcjeLC5EgOiNK9OFTvrhD2EPZkpi77f20xC2z-NfpMn-WspdEVf1ybFT9rqTVBT65rO8FuGnqLejC9ovJNjGW0XT60Kq-2N3RnaIBmEf73rMn8mkgbFmkwm61YOKKxIRnVjtxVvdRpOAy3PROu8BtdXlhrI8nCJ0V4u7uv4dp4e6LBbzLWMW2PM_5ZcMLn_SXmA"

  const val DARK_CAT_WOOD_FIRED_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrBYEnlSHTZIZ8ma_hgkyX4GNI1NqeM-ICB7gnsrJYoFnbFdq3-_JoQqGWzAdJ-cWEkGhAfrZ9lMDiug71u9T5jKoaoQBbwivbWnC-85zGqabVK65WLyJPpW8O1ojAAduO4sPS-t4k1OhILlVZZ-UMzRgMMOvu8fusbw7EZ953MhjsUUi7zNLzyea0_nWja7QSLf7cbwqc-LCRGT1emLfhijnXl1P7uCw2fe56eFSHvs-E8kJQ"

  const val DARK_CAT_CALZONES_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrB6pobGhsJjgTXRuD6La1-UmSjnslZpWwSFNo0UVihIsYrEfN3QV4ry8KcX7oC-JJ1ySH4Zx8TOVgmzUEI8b_RGu6g76IWFK2D8kW_IPXBiiox7y8L2MUxbWTK2Jwj-bsbY2ia9AYvAtdL2gwR5znHhU_OKHNiuBir-h9Jk_2y0o01bkAADHW1oOG9thPqQXPfzSKsCmXFEvEhsySbUtWM6Hgl58D4NDbrT_Uz-tJHpRaW3AQ"

  const val DARK_CAT_STARTERS_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrCRp2nxZDR7l-gU_clu_NaiFOxGjov4-ZDKPzlM4YB2N46J_ZRDWXOZy22_z9RsfkeLjj-qpExE2e3WGIwT5iSLjLZ6dyQkBABYnRYmFh4wkAhLbGT82o_nZsqjZuX-SLG_PelISPcId9eYwMckXe9_9BpMfa8UPPxsrIghLnwLRBUFwIXxEnWGUvnnoCG6Zbd5fgnLRTgW9moByM070UWfK3OOSsT0xsxeyHVx9UvSqco8gQ"

  const val DARK_CAT_SALADS_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrDhtMCDHcvEBdQ5c_mquxaow7SRnWvMGalrgw_s8PbgMyuDhf5blvFVujjVRrjqalhYpdyiXgI8ERVJgtlhSMxJqPTicGyAprS4FwdA39-PVkyJN6dT4NU7vNgEbg2aWJCiyI0V2iuH50F5wlHpjdhVDRE6Vp7Tz04zzu6Yo-ENj1tVJZA6xMYC5OswWntMfdv5cfIdqKHxfdLWrCOv2vgT4j4UT8B53sfnG8bNl91An9QC6g"

  const val DARK_CAT_DOLCI_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrAwg17bKsGdMNG63t3SiCRAPV16HYY8v2Pbdd9zRFbvw5AvMu4k2T3zC9vimFd7Mvms53hAWFESouveYpsX8RowF9MvkLw3YJQLw8JKc4rEgr68-YiQnlPHQDop5G6inVBpx6vBlRO5YP4p94yar5iUy4_x7-FNjgpKr0-6Ua10dKRWEND1tFqDXFcmDCrJFlzQG1j8LuOckdQfpmc94Q8ZaLsGZkFG_-GnWohtX72wV7GZEg"

  const val DARK_CAT_DRINKS_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrC4CzvutWg7UZqqYjv0_TZzZcU_lwltvn29yM1B3P2xp-lNig-qFobKvAOp-Lg8PjtcbHkRREZqdxvo3jjQsMWOSUAgieyFcMZWTHH86RTH5Wg5PysO3a_NckIpeOPkGD28WxT5qd_Rf1_chF9nHXRMp8nBX-8mUTZRXUIJP8Co4DDJFDiNjK0LDMrkRJ2QkrHleKW9rXqvNCD4-ROKM7BYfzCm0SFWh8gDmwliaynIOVXCmg"

  const val DARK_CAT_BANNER_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrBXF_mWB_ZcewI0EAChYeC5fpYqWeOupoydcGlRUHVsyFZZV6DtnSMJsGXzqAdEDZ_B21V0tCZMETJbwrC6xZtlaoP1toI2Jn702hL_znACYroFqTyiTY_U6sNgGlYj06eDP-H81LPAgGrcZbMleNfE8VWOAMPl0mQCGJaeHFvUKWtAdgnVRNmzakjC5MB86hgZxBrIHKzeIvG2RwEfEtmm2GxM74WfJOJWbilh_bbu2Gi-vw"

  const val DARK_PROD_PEPPERONI_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrDw4sh45I8X7oBZTTUQtaCHvUEKMiUrQlo9db1LbkVhqcSfjZ5_iNq_2l9Tn_yHzHeQzhOOEXiG3Fav6f6qrBfBLypxY88xMtnfubTDkNF2A0bdLHSULBu5IQE3WLiswVHIhwD60_uf4OwxmgmO0m-g3kGr5UJM63FRemuLmfoy0ni6plzj0FXnRRCv3TyRr8UCMi4Wdce_VYgK3PlbgxIxaUq59LzqKPfj2C5LI7UyIKcSkA"

  const val DARK_PROD_MARGHERITA_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrCBNNtRTKbZoD4zRxW4o5E2uipDAnLBVFt6EEiuzNrVo7sGbVVtYc6LU_ZlvCsEf7gacGJAZhfLepKyMzgp1Esp6mygBD3EuGVJc0l_UaqP6IP7x6rJO09Nu0emswXjVZ34ezgo633MZsPEgBqYFepaLLNTMdVARX_TrrViilURAckp2jL03-OP-BdJ4t5IDEh2WdsVfzIhsG8tUyvcqgH-A4zsi5emR70uOSNJik_4XWpDTQ"

  const val DARK_PROD_TRUFFLE_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrAVKVvpMh66RgBKhNgEzyTRCko9Ks0DfbH_VaHnB1_FOoAaPH3o68aj0TfE-1Dq-5yNORPasgf_k82NOh5sHEnelWRlUCzGXMLh-8L_CF_Nh3_jKQKU_tDtxr2WE_MszGs3VyiFOXSYCOBbxPcbgP0JgbEAEr3oF8IbmIBGkb28MrC4oHXkwk3yIyIq4szU7oT1KcNj77vebFIbqEyXr5JyLyV62qSRgqS6oUG-wAGKygxVJQ"

  const val DARK_PROD_DIAVOLA_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrDWYgSHV8XfCYqupGL6HnJO3f-vEpH_LHt-Vtrt3hFMx3lVLUdX-FAO6_Sj4xNekXjhA032Rg6V5chqqV5-OtSZcYSJNzHdFBSEWN7_bavYbpGvmCFiDZ0i8zwVkNAAdpNLbF5S8vgFDmHVKK9ymN-8IipND4cKidFZduoqq82lJQ8fR1MJ-h9Kjg1lihE9MRdUUY1ZItf4lSwMKUr9VZuZ4LPYI9wD4O2xrGzTo7hgX81s"

  const val DARK_REWARD_MARGHERITA_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrAQ_hXbCP_Buf8l-IEN6f7ApXDseOv4s79GL2Axfq4a_nJJJtlmoTNfKaoTkMMqe7pI2p0puH9O_iQFmcN--4hRbXW0dyHfBfP5BhOsi2ArSt52HLqQ7jmqsukQM3IY_2PZgQuqy7tS23UOKUsI04p-Piii0mE9RJbt2ddHfDkoRaMMgkLLkiF-8lQSOtKgzIVo54-JukaYH70yHbd-l98X6T1vtEyImVeyokvG2rmYd_VfyA"

  const val DARK_REWARD_KNOTS_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrC0Tk-IF7PY3pgjYpjVwnqhvN_un-7ewk0uyIc5PiFGA6Z8GSDo8dlhkd8Ri1en9Qv58cB02yEqEs1nHAq4GKOP0jL0tsMku5pWV2NPtON0Bitd1HsEif1bXslfmPpgYegVcPnmYQh6h8WPmUvm9CK526NL0DUey_RWPGbr5eqiqwBHhTd6Ki-n9rRddmvOUmDVjTytdVsnzs-PiHv5XS3FHg2YLcyeLhptS1LiAUUmJ9gQ-A"

  const val DARK_REWARD_TIRAMISU_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrAqLokYfbeajNKcHkxTHfSJRc5g05RlLZM9ilGxIlK7GPt_FfDJKGprD8UG6TSJvKoBr5VT2waogXCFHZaf42XxpG_FsDI-P2fLWmWPa6fASpzmA2r-sxzg2WyiP5Uynl05HjzRh-eAjP33BunqMqH-ifzoqpDuwen_BJoi4y8IzFczgocS7LbYMixIh-fHOuXWQ95rnLK8u0FQ1vr_2sXr191_rWrJUIGBkhq2iQsYZRNang"

  const val DARK_REWARD_EVOO_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrC0knZObnu-P4cnXDkxnf-ndysX4TTx_7HMADrq5r5Gp1SAiVkqaNi0-L3L45-tIY9bh25kSzvmSFHZf3Epd5q42w-5igjqjfqiA-dF94Vl0SLQ1K1dGWq4b9BrR_uRrebSRAsXrIGaLMbsPy1IIUmrrVLD43FV4LBmx32mshCaEUAiLPC7bRwHPQSiTj20DVLlii7g8x6SxL8hBvjtA5sQLp763thLElnQQ6psO6CnT6WAmg"

  const val DARK_HEARTH_CAM_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrAjaU58Io4ri8EoP5xBvqTrsM5KKQkyiWwm8Od9dVUpO73KMYsa4D6XnYQlF5zfKdBwFtFTbZiBeFNyLvldBuPJGnCjVv03kx2zSQD-HryI16zM1_u3x7BvNnfwBKd8pc_k3ThvQGwP1OvLW1jL9r90AbzWcXqSOjHNHya9EhIHEHw1lr81VIIPyiGBzIpSuQQuDRvm5rSSZ4c3Y76re0ynuej_PZNllpkO_7LrIG9I1IFNPQ"

  const val DARK_SEARCH_SUGGESTION_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrDZNBOOAr3dfvzkXu8UHfJgBke5ruGKmESqO8rnwHthNtTIfloh3NpU0qlgcr1-LVpT8RO20RO6IRu6XD9MGYMBpk-5fGUrdKio1Hcc8WKKcyOkb95d4kdSyOaJgNNMLHn63QbEmQiPlsJTPxu1NdAxBZ5-xUj1q8P8oz8AIkddvwsr8i348H9qDwwpwTn3G91USjBtECujpLkHmz3ufZnar9kn93YnllVRkpnBRMkqSp4Geg"

  const val DARK_SR_PEPPERONI_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrBYVrao498BeYnS4CDHRP9G8OkJBCpARKq0Ah59zdSp8a__YKVUpnDXS284U26xf53_rU0ySYQd8pIKESQRJv1nRo7ghDB9_6T5qe8Qqe3225u5L25aNIHzDMFZx1ErF9dVKcXfEbUKvivfPwDg1JxkXYFM6nrIypmV2YbSuxHe4L97wnZuI9dr9iyHnqqduk7_cTWtGHmh4hZQx0dGJIvoqRqpcPL1DV7FrJ0vRqabDHMtqQ"

  const val DARK_SR_DIAVOLA_URL =
    "https://images.unsplash.com/photo-1628840042765-356cda07504e?auto=format&fit=crop&w=600&q=80"

  const val DARK_SR_KNOTS_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrCDVMnA_FkWpoiGktjA4vPYcwNl2drBKtf47yYNkynVR-97sQD1ipQfRzQIFw4O7SM16t8YRCtENUzjyfnXQOMLnGYorYmcSQyyf7_26rLPlhkz6WzCTMKAqHHD5K42I9k7BnBk8S0Xsc4xafUSK_b0SGcZA9QSXNnDMv2K8gN5zrv7uFoUeCPAcVNIWNnS2n0MHmLUN0UKpcxxl4zseKD5hMEGdDkTxb5Q-1ph7f8vfWaH"

  const val DARK_SR_CALZONE_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrB9dvQ8Cy-980wLatNTzApngfYio824iW60J_H-21IScBeBEji7qaaGsyu4yyKml3GPEQTKBsjPEhZBc3J5WNwW7gjvKfD3wNV9azSoJsvuapTi7RwqGd-XpQsnWjU9PmVdA7BEMkfxbd_cqYyWtY3Fbj7ivAptYm5_TkCTJ-q4dnlt43WUQ4ePn1v6cQ1rESYSjfCS0GBR2qTg02710j35LaKIEtB_pNzjTXrZEu_vfH13"

  const val DARK_FAV_PEPPERONI_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrCOWmcPaCMiS8ml-ZCBi9UXS1dNtq4HOfYl9u3KcnDGTERVVstwXiTpK3NaBPmh-t8jUKFCY4q35w70RZrwOdbwPCF1F8ZUll6S49F-Ucj4auw9zB41dzmifdJj4hA-B5f9-cbO2OOQtav9gjbz0iKKQMVIhMdSYua-ru2ZHeEj5w1yKTL7TgxPj1q9EwriFsTyWb3Q3ImVHeDf3JsMSwahb3VdqsPS9WXPDsja6menW9-cUA"

  const val DARK_FAV_MARGHERITA_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrAtOJbnC_zj2sm_ZibbwpKVQsKTAe3vKxXrM5xbEIlz3Bu_J27MxXqHTCN1yocH-zQgtjHLdVuEK3lIH4RuTeKps2wooVEloCwYeyy-OeZzdDDfDEhttz-TBVtve9Xxt04PbXJ2ijPN1NLv3H5XP9CSq9zKsXAbo1-rVRzcb3k7qglofv5v8kaZcmXIqI3TwA8KV7hBgOQfbStTtL30ggIr_bJAi1KJZJmH9ySaT58y0ZbpLw"

  const val DARK_FAV_KNOTS_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrCgNEu6l750oV1XITDW0IzE9IMUS_feom4SuRZy_emHks2jvvR7cPC6hVz82IE6aaj_VuRgdECZNmQSeOP0UkoXCIc66ADcOwMVgRUxjzJd9H5GuDw4N1u78obIgHDkZHR73dA-ZBN7S7VJ32kE1o1bUQ-9mb60K8I3VA6x34uEZl4DXURApruvQmuLpCKI7bz1f7tI7IkdC5bcBakjiCNZtIF8r5wz3amN2GUycmPwJeZsAQ"

  const val DARK_FAV_DIAVOLA_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrDhinTqTNfng5Hgh8Z1fvhVpmB5juLah9HKmv_MvrVRMN-0AqF-sxhpx98G8oTSyPs-XlHKlDHby3PFDTRmpdjNcj_awL-pA7a7crUvPIJfjQTi8ncwIKd2qxg8UdCcV3NDd_TukwWLTVVV5Yxs84e-V_K-bSFslVjGBPM90fu2Ey1siHGCUeswpikosEJJ2E4jZhT7NP6WfSysIuSJRaJ_W2mThTT496DeDD3dXQzPViTClg"

  const val DARK_FAV_GARLIC_DIP_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrB9stCERsLa96flQEWBHBb-ZjrgwTIeBeH4o8hRE7nSMQLOuty2U78MP9rCl7qqzYjdWZdj8_0V9rx7CWXjvgznhkGQj9P_jsgUARFX9qnV70E5q8JdUDqpQJTK-8MkbD2jS5DT-AR3yrTektSmh3CIcgI6CFeiUsyzKUQPLA9NiRqg42GcExrfAysg_0170PA6kdGNbhkrY9q7Fm9lNLGD4GQ79_bkuashadYY3JPb-SPHQQ"

  const val DARK_FAV_SODA_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrDh5w-WmEgrc_qgy3ZmIMZfhXfKQKQEDlTN2U8qAQeLs7hTUMp7gFd49dq01OfbAQuHhvqrFgyffAd-xR32zilS-W1TiiOxK1FlLpqb6Ot9ithj-E4qw8C9-T7K4SLn3DF-92Th-2s1GplLFXm7M93fvsqYrUuVjC5ZUxcNeG1g7j9MSCNPXI_-6FbC_RxKh670CXDkI7_SjE9mvzhcot8R4HflEzyZkbTydvjLTIj1MCL3Nw"

  const val DARK_FAV_TIRAMISU_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrAC8oCBv-TzUpzGT-j_8tGpGe41hVywP2wO6E2Ien1s0WJBnWwYbnGZiti5xJGJaw7kHQKm2Z1j1JkytJx9pD6kqt9u2l0YVd5P87u6xbks9cvoidYLyEoRFx_4rMSY0tHzTbFbxlHWn3hKBlb-PNF-M9TGGB3Tv_93V2WVWDFjn6PWvz1VM9qRz5mMmuidOMkdCFkpue58DhZlzjgKECiPssGUhfIJJ0A2zU9cNBIWzCRXBw"

  const val DARK_ORDER_ACTIVE_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrBLQDlPy3zbH8ZhQkqbUPSFS5CC69pGIodJrhdKC_F8zEbaDgKNk79z_YGS2nr1CXehNBu_QQpF2WkzRYVa4DlMjNW72zXS2YlUPAQ1Ul4iBflTu0sYF1FwQhjbdJ884I6n4_goZBpYFJVQaclDslYcblxe9NvDw8kaAJ2mKou4eDBYQKNMgfFtCVFW5eCu6lJSLf1haJbc1MqOSS9pBUuTMVF02NRdReJDwcy-JfyQ_1-X"

  const val DARK_ORDER_DIAVOLA_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrCswKwIBKsvX4WfjYBozizrpqzVNOxI0Qoh_timYpkj1VgQoTDkd_KOHfFeNFSCer2dlm0HSgbccPDZARnNU65ulciXiFuVP3ski8xNZXr8S1mx38_MU6xR1gDJTO9ZqWLN_irFlcsZ_lMktO3WnObHO9OlrVbN73F-y_fJxv8fKsibQkmWW3yS0pd9RnhkYynQ_lLlJXcLREeXvYvULmKMmH-OFBecZSCxRWdO5QrNWh0NlA"

  const val DARK_ORDER_VERACE_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrAfw9mkk8Pn4fi9gVxEUbKXZ77Bzp0CfEuWZVXWh2duHu4JgaN-5AyS-24qVeL0c_juJXY9aU6yQBSDfVh_TcFXNHs3c8JRnXDjmCzdzgmqtM6NIv-QaNlRaMPqvztOoQAT60i6gM5O0GHiV7Wwrc2Bj8BtJCpae5o0J1_vyBi09zv-nmoY-PqYaal0RxAewjVdy12L-wsOIDQ1XklKTOOwJ-GSQFlv5dHbSHUqTNXrIi57dw"

  const val DARK_OD_COURIER_MARCO_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrDnP_04GUj2ALArSyxPC9e1yfkz-0Hv9sdxKp8MnFbJZr5ZBAusX-O_QRaZU3DNMo4wcZzIWKjlH8W8d3kDJfl-a39hV2m9LzB2JcbGAgqISqRPH6kZZRs3_kSb7Z8w66lSSjHWsHnWCUV7PjTmzfw6xTyv73McEhWlyUBro-BupM1h-af4_VIWteX1p1VrM9KyBGnkpVyYiZXvVFiY0za-y7vgRTD9muaDJ28lmM-TYEKaxg"

  const val DARK_OD_PEPPERONI_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrB-0FGncrJALqY_P_xDpeO4nQ1m8Q7DBslSBvmNtDodYXaksAB3SKlFx9tpCBIAyo127shiT06Al07XemlbTGaRGkYy04rMgwDOyUsCPdtTp3Lo4t0nuWDn1NKqtAlNWlIHstNvuM3fA91JZkLDtkWsparCsejZ8aIzTbYW_cN0KdnO7ZlAVD_kY5rX3_7Hj2gCSgrReCjZ5HjQP0d_uU5kwZU1a1Uc4OCZwv887sCKHE2c"

  const val DARK_OD_MARGHERITA_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrAfz5lS5eT7SIFPJ6YiEPU9fLfm4CrqTAbquhlnZY9lKjt5yb2x_lRk0sd4BpASw-wNtx5j9Kvu9D2HTPZubLsixEh7tJ9m-K0KUNHcC74sYp0Cs4GoL_UNqnVrDUpcIhEkEqWcL5reCeBn4gdhXodS8DGkXbhlUeg_IMzDFwggQjptLJSFmBUGNdoqYs4cRy2lbOz81vMocctDars9bn-O6b8eQ-MdFQhPF5hvFHA1idlLFQ"

  const val DARK_OD_KNOTS_URL =
    "https://lh3.googleusercontent.com/aida/ALJJyrBXMehApqV4wZZtH7hAqbMB0RMCA5QimNwElJn3y08adL9yv_TsHWchRjbbDXJwjTLkN0XESKMBp_mqVb8v7bFNX8oMXa6360kpgu6GUQWTjJ2JdqookocZoXEPn5tmGUKXzJQhfat5Td7wU5A91iNrkZB9M-aVqs_N_ZqIK1LBKqQQXrYR5kajKmZTCiZHm0R1ByqTJdMAaEOF6YEOpsyy_PYe5DFefIo8Qe3W5VcJyMEZ"

  fun resolveCollectionImage(collection: CuratedCollection, isDark: Boolean): String =
    if (!isDark) collection.imageUrl
    else
      when (collection.id) {
        "wood_fired_neapolitan" -> DARK_CAT_WOOD_FIRED_URL
        "artisanal_calzones" -> DARK_CAT_CALZONES_URL
        "signature_sides" -> DARK_CAT_STARTERS_URL
        "fresh_salads" -> DARK_CAT_SALADS_URL
        "dolci_drinks" -> DARK_CAT_DOLCI_URL
        "romana_crispy" -> DARK_PROD_TRUFFLE_URL
        else -> collection.imageUrl
      }

  fun resolveMenuItemImage(item: MenuItem, isDark: Boolean): String =
    if (!isDark) item.imageUrl
    else
      when (item.id) {
        "margherita", "burrata_marinara_gf" -> DARK_PROD_MARGHERITA_URL
        "hot_honey_pepperoni" -> DARK_PROD_PEPPERONI_URL
        "wild_truffle_shiitake", "cacio_pepe_bianca" -> DARK_PROD_TRUFFLE_URL
        "diavola_calabrese" -> DARK_PROD_DIAVOLA_URL
        "artisanal_ricotta_calzone" -> DARK_SR_CALZONE_URL
        "garlic_herb_knots", "truffle_burrata_knots" -> DARK_SR_KNOTS_URL
        "radicchio_arugula_salad" -> DARK_CAT_SALADS_URL
        "tiramisu_al_forno" -> DARK_FAV_TIRAMISU_URL
        "blood_orange_aranciata", "chinotto_espresso_soda" -> DARK_CAT_DRINKS_URL
        else -> item.imageUrl
      }

  val curatedCollections: List<CuratedCollection> =
    listOf(
      CuratedCollection(
        id = "wood_fired_neapolitan",
        title = "Wood-Fired Neapolitan",
        subtitle = "12 artisanal pizzas • 48-hour fermented dough",
        badgeLabel = "850°F Stone Deck",
        filterGroup = "wood-fired",
        itemCountLabel = "12 items",
        isPopular = true,
        imageUrl = MARGHERITA_URL,
        fallbackResId = R.drawable.img_pizza_margherita_1795872894103,
      ),
      CuratedCollection(
        id = "romana_crispy",
        title = "Romana Crispy",
        subtitle = "Thin-rolled Roman crusts with audible crunch",
        badgeLabel = "Stone Crisp Bake",
        filterGroup = "crispy",
        itemCountLabel = "8 items",
        isPopular = false,
        imageUrl = ROMANA_CRISPY_URL,
        fallbackResId = R.drawable.img_pizza_truffle_1795872895656,
      ),
      CuratedCollection(
        id = "artisanal_calzones",
        title = "Artisanal Calzones",
        subtitle = "Folded sourdough pockets with bubbling mozzarella",
        badgeLabel = "Folded Hearth",
        filterGroup = "crispy",
        itemCountLabel = "5 items",
        isPopular = false,
        imageUrl = CALZONE_URL,
        fallbackResId = R.drawable.img_pizza_pepperoni_1795872895235,
      ),
      CuratedCollection(
        id = "signature_sides",
        title = "Signature Sides & Knots",
        subtitle = "Hand-tied garlic herb knots & whipped burrata focaccia",
        badgeLabel = "Baked to Order",
        filterGroup = "sides",
        itemCountLabel = "9 items",
        isPopular = false,
        imageUrl = GARLIC_KNOTS_URL,
        fallbackResId = R.drawable.img_garlic_knots_1795872894878,
      ),
      CuratedCollection(
        id = "fresh_salads",
        title = "Fresh Salads",
        subtitle = "Crisp Mediterranean greens, olives & aged pecorino",
        badgeLabel = "Farm Harvest",
        filterGroup = "sides",
        itemCountLabel = "6 items",
        isPopular = false,
        imageUrl = FRESH_SALAD_URL,
        fallbackResId = R.drawable.img_garlic_knots_1795872894878,
      ),
      CuratedCollection(
        id = "dolci_drinks",
        title = "Dolci & Italian Drinks",
        subtitle = "House-made Tiramisu Al Forno & Sicilian craft sodas",
        badgeLabel = "Dolci & Spritz",
        filterGroup = "dolci",
        itemCountLabel = "7 items",
        isPopular = false,
        imageUrl = DOLCI_DRINKS_URL,
        fallbackResId = R.drawable.img_pizza_margherita_1795872894103,
      ),
    )

  val menuItems: List<MenuItem> =
    listOf(
      MenuItem(
        id = "margherita",
        name = "San Marzano Margherita",
        description =
          "Wood-fired crust, buffalo mozzarella, fresh basil, San Marzano DOP tomato sauce & cold-pressed EVOO.",
        basePrice = 16.50,
        rating = 4.9,
        reviewCount = 420,
        prepTime = "15-20 min",
        prepMinutes = 15,
        metaTag = "12\" Hand Tossed",
        category = MenuCategory.WOOD_FIRED,
        badge = DietaryBadge.VEGETARIAN,
        calories = 690,
        isVegetarian = true,
        isSpicy = false,
        isPizza = true,
        imageResId = R.drawable.img_pizza_margherita_1795872894103,
        imageUrl = MARGHERITA_URL,
        priceFromLabel = 14.00,
        personalPrice = 14.00,
        mediumPrice = 16.50,
        largePrice = 21.00,
        isChefPick = true,
        collectionIds = listOf("wood_fired_neapolitan"),
      ),
      MenuItem(
        id = "hot_honey_pepperoni",
        name = "Hot Honey Cupped Pepperoni",
        description =
          "Charred pepperoni cups, Mike's hot chili honey drizzle, fresh oregano, aged mozzarella & hot habanero heat.",
        basePrice = 20.50,
        rating = 4.95,
        reviewCount = 580,
        prepTime = "15-22 min",
        prepMinutes = 16,
        metaTag = "48h sourdough",
        category = MenuCategory.SPICY_BOLD,
        badge = DietaryBadge.BESTSELLER,
        calories = 780,
        isVegetarian = false,
        isSpicy = true,
        isPizza = true,
        imageResId = R.drawable.img_pizza_pepperoni_1795872895235,
        imageUrl = PEPPERONI_URL,
        defaultHotHoneyChecked = true,
        priceFromLabel = 16.00,
        personalPrice = 16.00,
        mediumPrice = 19.00,
        largePrice = 23.50,
        isChefPick = true,
        isQuickCraving = true,
        collectionIds = listOf("wood_fired_neapolitan"),
      ),
      MenuItem(
        id = "wild_truffle_shiitake",
        name = "Wild Truffle & Roasted Shiitake",
        description =
          "Fontina, caramelized sweet onions, black truffle oil infusion, roasted wild shiitakes & organic garden thyme.",
        basePrice = 21.00,
        rating = 4.88,
        reviewCount = 310,
        prepTime = "18-24 min",
        prepMinutes = 18,
        metaTag = "White Sauce",
        category = MenuCategory.WHITE_TRUFFLE,
        badge = DietaryBadge.CHEF_SPECIAL,
        calories = 740,
        isVegetarian = true,
        isSpicy = false,
        isPizza = true,
        imageResId = R.drawable.img_pizza_truffle_1795872895656,
        imageUrl = TRUFFLE_URL,
        priceFromLabel = 18.00,
        personalPrice = 18.00,
        mediumPrice = 21.00,
        largePrice = 25.50,
        isChefPick = true,
        collectionIds = listOf("wood_fired_neapolitan", "romana_crispy"),
      ),
      MenuItem(
        id = "diavola_calabrese",
        name = "Diavola Calabrese & Nduja",
        description =
          "Spreadable spicy Calabrian nduja, soppressata, fior di latte, pickled Fresno chilies & wood-charred sourdough rim.",
        basePrice = 19.50,
        rating = 4.84,
        reviewCount = 215,
        prepTime = "16-22 min",
        prepMinutes = 17,
        metaTag = "Calabrian Heat",
        category = MenuCategory.SPICY_BOLD,
        badge = DietaryBadge.BESTSELLER,
        calories = 810,
        isVegetarian = false,
        isSpicy = true,
        isPizza = true,
        imageResId = R.drawable.img_pizza_pepperoni_1795872895235,
        imageUrl = PEPPERONI_URL,
        priceFromLabel = 16.50,
        personalPrice = 16.50,
        mediumPrice = 19.50,
        largePrice = 24.00,
        isQuickCraving = true,
        collectionIds = listOf("wood_fired_neapolitan"),
      ),
      MenuItem(
        id = "burrata_marinara_gf",
        name = "Charred Marinara & Confit Garlic (GF)",
        description =
          "72h gluten-free ancient grain crust, slow-roasted confit garlic, San Marzano tomato, oregano & olive oil drizzle.",
        basePrice = 17.50,
        rating = 4.79,
        reviewCount = 164,
        prepTime = "14-18 min",
        prepMinutes = 14,
        metaTag = "Vegan & GF",
        category = MenuCategory.VEGAN_GF,
        badge = DietaryBadge.VEGAN_GF,
        calories = 590,
        isVegetarian = true,
        isSpicy = false,
        isPizza = true,
        imageResId = R.drawable.img_pizza_margherita_1795872894103,
        imageUrl = MARGHERITA_URL,
        priceFromLabel = 15.00,
        personalPrice = 15.00,
        mediumPrice = 17.50,
        largePrice = 22.00,
        isVegan = true,
        isGlutenFree = true,
        collectionIds = listOf("wood_fired_neapolitan"),
      ),
      MenuItem(
        id = "cacio_pepe_bianca",
        name = "Cacio e Pepe Bianca",
        description =
          "Cracked Tellicherry black pepper, 30-month aged Parmigiano-Reggiano crema, Pecorino Romano & fior di latte.",
        basePrice = 18.50,
        rating = 4.86,
        reviewCount = 198,
        prepTime = "14-20 min",
        prepMinutes = 15,
        metaTag = "White Sauce",
        category = MenuCategory.WHITE_TRUFFLE,
        badge = DietaryBadge.VEGETARIAN,
        calories = 720,
        isVegetarian = true,
        isSpicy = false,
        isPizza = true,
        imageResId = R.drawable.img_pizza_truffle_1795872895656,
        imageUrl = TRUFFLE_URL,
        priceFromLabel = 15.50,
        personalPrice = 15.50,
        mediumPrice = 18.50,
        largePrice = 23.00,
        collectionIds = listOf("wood_fired_neapolitan", "romana_crispy"),
      ),
      MenuItem(
        id = "romana_crudo_arugula",
        name = "Romana Crudo & Wild Arugula",
        description =
          "Ultra-crispy thin Roman crust with prosciutto crudo, peppery baby arugula, shaved Parmigiano & lemon EVOO.",
        basePrice = 19.50,
        rating = 4.87,
        reviewCount = 152,
        prepTime = "12-16 min",
        prepMinutes = 13,
        metaTag = "Thin Roman",
        category = MenuCategory.WOOD_FIRED,
        badge = DietaryBadge.CHEF_SPECIAL,
        calories = 670,
        isVegetarian = false,
        isSpicy = false,
        isPizza = true,
        imageResId = R.drawable.img_pizza_truffle_1795872895656,
        imageUrl = ROMANA_CRISPY_URL,
        isChefPick = true,
        collectionIds = listOf("romana_crispy"),
      ),
      MenuItem(
        id = "artisanal_ricotta_calzone",
        name = "Baked Ricotta & San Marzano Calzone",
        description =
          "Golden semolina-dusted sourdough folded around creamy sheep ricotta, fior di latte, basil & warm marinara.",
        basePrice = 17.50,
        rating = 4.83,
        reviewCount = 119,
        prepTime = "16-20 min",
        prepMinutes = 17,
        metaTag = "Folded Hearth",
        category = MenuCategory.WOOD_FIRED,
        badge = DietaryBadge.VEGETARIAN,
        calories = 750,
        isVegetarian = true,
        isSpicy = false,
        isPizza = true,
        imageResId = R.drawable.img_pizza_pepperoni_1795872895235,
        imageUrl = CALZONE_URL,
        isChefPick = true,
        collectionIds = listOf("artisanal_calzones"),
      ),
      MenuItem(
        id = "garlic_herb_knots",
        name = "Garlic Herb Knots",
        description =
          "Aged 24mo parmesan, whipped garlic butter, fresh parsley & house marinara dip.",
        basePrice = 8.50,
        rating = 4.92,
        reviewCount = 490,
        prepTime = "10-14 min",
        prepMinutes = 10,
        metaTag = "6 pieces",
        category = MenuCategory.SIGNATURE_SIDES,
        badge = DietaryBadge.ARTISAN_SIDE,
        calories = 430,
        isVegetarian = true,
        isSpicy = false,
        isPizza = false,
        imageResId = R.drawable.img_garlic_knots_1795872894878,
        imageUrl = GARLIC_KNOTS_URL,
        isQuickCraving = true,
        collectionIds = listOf("signature_sides"),
      ),
      MenuItem(
        id = "truffle_burrata_knots",
        name = "Whipped Burrata & Hearth Focaccia",
        description =
          "Wood-blistered rosemary focaccia strips served with cold-spun Pugliese burrata & black truffle salt.",
        basePrice = 11.00,
        rating = 4.89,
        reviewCount = 175,
        prepTime = "10-15 min",
        prepMinutes = 11,
        metaTag = "Shares 2-3",
        category = MenuCategory.SIGNATURE_SIDES,
        badge = DietaryBadge.ARTISAN_SIDE,
        calories = 480,
        isVegetarian = true,
        isSpicy = false,
        isPizza = false,
        imageResId = R.drawable.img_garlic_knots_1795872894878,
        imageUrl = GARLIC_KNOTS_URL,
        isChefPick = true,
        collectionIds = listOf("signature_sides"),
      ),
      MenuItem(
        id = "radicchio_arugula_salad",
        name = "Mediterranean Radicchio Salad",
        description =
          "Crisp radicchio & baby arugula with heirloom cherry tomatoes, Kalamata olives, pecorino & oregano vinaigrette.",
        basePrice = 13.50,
        rating = 4.78,
        reviewCount = 134,
        prepTime = "8-12 min",
        prepMinutes = 9,
        metaTag = "Fresh Harvest",
        category = MenuCategory.SIGNATURE_SIDES,
        badge = DietaryBadge.VEGETARIAN,
        calories = 310,
        isVegetarian = true,
        isSpicy = false,
        isPizza = false,
        imageResId = R.drawable.img_garlic_knots_1795872894878,
        imageUrl = FRESH_SALAD_URL,
        isGlutenFree = true,
        collectionIds = listOf("fresh_salads", "signature_sides"),
      ),
      MenuItem(
        id = "tiramisu_al_forno",
        name = "Tiramisu Al Forno",
        description =
          "Espresso-soaked savoiardi, whipped mascarpone zabaglione & single-origin dark Dutch cocoa dusting.",
        basePrice = 11.00,
        rating = 4.94,
        reviewCount = 285,
        prepTime = "Chilled",
        prepMinutes = 5,
        metaTag = "House-made Dolci",
        category = MenuCategory.SIGNATURE_SIDES,
        badge = DietaryBadge.CHEF_SPECIAL,
        calories = 420,
        isVegetarian = true,
        isSpicy = false,
        isPizza = false,
        imageResId = R.drawable.img_garlic_knots_1795872894878,
        imageUrl = TIRAMISU_URL,
        isChefPick = true,
        isQuickCraving = true,
        collectionIds = listOf("dolci_drinks"),
      ),
      MenuItem(
        id = "blood_orange_aranciata",
        name = "Blood Orange Aranciata",
        description =
          "Sicilian Moro blood oranges cold-pressed with sparkling spring water & organic cane sugar.",
        basePrice = 3.25,
        rating = 4.91,
        reviewCount = 260,
        prepTime = "Chilled",
        prepMinutes = 2,
        metaTag = "330ml Glass",
        category = MenuCategory.CRAFT_SODAS,
        badge = DietaryBadge.CRAFT_DRINK,
        calories = 110,
        isVegetarian = true,
        isSpicy = false,
        isPizza = false,
        imageResId = R.drawable.img_pizza_margherita_1795872894103,
        imageUrl = DOLCI_DRINKS_URL,
        isVegan = true,
        isGlutenFree = true,
        collectionIds = listOf("dolci_drinks"),
      ),
      MenuItem(
        id = "chinotto_espresso_soda",
        name = "Amalfi Limonata Fizz",
        description =
          "Zesty coastal lemon juice balanced with botanical rosemary sprig and crisp micro-bubbles.",
        basePrice = 3.50,
        rating = 4.85,
        reviewCount = 142,
        prepTime = "Chilled",
        prepMinutes = 2,
        metaTag = "330ml Glass",
        category = MenuCategory.CRAFT_SODAS,
        badge = DietaryBadge.CRAFT_DRINK,
        calories = 95,
        isVegetarian = true,
        isSpicy = false,
        isPizza = false,
        imageResId = R.drawable.img_pizza_truffle_1795872895656,
        imageUrl = DOLCI_DRINKS_URL,
        isVegan = true,
        isGlutenFree = true,
        collectionIds = listOf("dolci_drinks"),
      ),
    )

  val extraToppings: List<ExtraTopping> =
    listOf(
      ExtraTopping("hot_honey", "Extra Hot Honey Drizzle", 1.50),
      ExtraTopping("burrata", "Fresh Burrata Cloud", 3.50),
      ExtraTopping("mushrooms", "Roasted Wild Mushrooms", 2.00),
      ExtraTopping("basil", "Fresh Sweet Basil", 0.00),
    )

  val pairings: List<PairingItem> =
    listOf(
      PairingItem(
        id = "blood_orange_aranciata",
        name = "Blood Orange Aranciata",
        price = 3.25,
        isBeverage = true,
        fallbackImageResId = R.drawable.img_garlic_knots_1795872894878,
      ),
      PairingItem(
        id = "truffle_crema_dip",
        name = "Truffle Crema Dip",
        price = 1.75,
        isBeverage = false,
        fallbackImageResId = R.drawable.img_garlic_knots_1795872894878,
      ),
      PairingItem(
        id = "amalfi_limonata",
        name = "Amalfi Limonata Fizz",
        price = 3.50,
        isBeverage = true,
        fallbackImageResId = R.drawable.img_garlic_knots_1795872894878,
      ),
      PairingItem(
        id = "chili_honey_cup",
        name = "Habanero Chili Honey Cup",
        price = 1.50,
        isBeverage = false,
        fallbackImageResId = R.drawable.img_garlic_knots_1795872894878,
      ),
    )

  val savedAddresses: List<DeliveryAddress> =
    listOf(
      DeliveryAddress(
        id = "addr_home",
        label = "HOME",
        street = "742 Evergreen Terr, Apt 4B",
        instructions = "Leave at front door. Intercom code: #4902",
        recipientName = "Alex Rivera",
        phone = "+1 (555) 019-2834",
        apartment = "Apt 4B, Floor 4",
        locality = "Springfield Heights",
        cityState = "Springfield, OR",
        postalCode = "97477",
        tag = com.example.model.AddressTag.HOME,
        isDefault = true,
        distanceMiles = 3.2,
      ),
      DeliveryAddress(
        id = "addr_studio",
        label = "WORK / STUDIO",
        street = "1200 Artisan Way, Suite 300",
        instructions = "Front desk reception on 3rd floor",
        recipientName = "Alex Rivera",
        phone = "+1 (555) 019-2834",
        apartment = "Suite 300",
        locality = "Artisan District",
        cityState = "Springfield, OR",
        postalCode = "97477",
        tag = com.example.model.AddressTag.WORK,
        isDefault = false,
        distanceMiles = 4.6,
      ),
      DeliveryAddress(
        id = "addr_parents",
        label = "PARENTS",
        street = "88 Olive Grove Lane",
        instructions = "Side garden gate. Please ring doorbell gently.",
        recipientName = "Marta & Carlo Rivera",
        phone = "+1 (555) 843-1992",
        apartment = "",
        locality = "Olive Grove",
        cityState = "Springfield, OR",
        postalCode = "97477",
        tag = com.example.model.AddressTag.OTHER,
        isDefault = false,
        distanceMiles = 6.4,
      ),
    )

  fun timelineForStep(order: TrackedOrder): List<OrderTimelineStep> =
    listOf(
      OrderTimelineStep(
        stepNumber = 1,
        title = "Order Placed",
        timeLabel = order.placedAtLabel,
        subtitle = "Confirmed • Paid $${"%.2f".format(order.totalPaid)} via ${order.paymentMethod}",
      ),
      OrderTimelineStep(
        stepNumber = 2,
        title = "Dough Prepped & Stretched",
        timeLabel = "7:15 PM",
        subtitle = "Pizzaiolo Luca ladled San Marzano sauce & topped",
      ),
      OrderTimelineStep(
        stepNumber = 3,
        title = "Baking in Wood-Fired Oven",
        timeLabel = if (order.currentStepIndex == 2) "NOW" else "7:24 PM",
        subtitle = "Crisping crust with charred leopard spots in Deck Heat.",
        badgeLabel = "850°F Deck Heat active",
      ),
      OrderTimelineStep(
        stepNumber = 4,
        title = "Thermal Packaging & Courier Handoff",
        timeLabel = if (order.currentStepIndex == 3) "NOW" else "Est. 7:32 PM",
        subtitle = "${order.courierName.substringBefore(" ")} V. assigned with insulated thermal box",
      ),
      OrderTimelineStep(
        stepNumber = 5,
        title = "Handover at Door",
        timeLabel = if (order.currentStepIndex >= 4) "ARRIVED" else "Est. ${order.etaWindow}",
        subtitle = "Contact-free delivery • ${order.address}",
      ),
    )

  val defaultActiveOrder =
    TrackedOrder(
      orderNumber = "#PZB-89241",
      etaWindow = "7:45 PM – 7:55 PM",
      etaDetail = "18–24 mins total (9 min bake remaining + 12 min courier transit)",
      statusBadge = "Live In Oven",
      heroHeadline = "Your artisan crust is puffing up at blistering 850°F in our oak-wood oven!",
      currentStepIndex = 2,
      placedAtLabel = "7:12 PM",
      deliveryWindowLabel = "7:45-7:55 PM",
      subtotal = 45.50,
      promoDiscount = 9.10,
      deliveryFee = 0.0,
      tax = 3.64,
      totalPaid = 40.04,
      paymentMethod = "Razorpay",
      address = "742 Evergreen Terr, Apt 4B",
      deliveryNote = "Drop off at door. Intercom code: #4902. Please do not ring buzzer.",
      courierName = "Marco Valenti",
      courierRating = 4.96,
      courierVehicle = "Vespa E-Scooter • Insulated Heat-Vault",
      courierHint = "Marco is staged 0.4 miles away awaiting oven discharge.",
      items =
        listOf(
          OrderSummaryItem(
            name = "Hot Honey Cupped Pepperoni",
            details = "Crispy cups • Mike's Hot Honey • Basil",
            quantity = 1,
            lineTotal = 20.50,
          ),
          OrderSummaryItem(
            name = "San Marzano Margherita",
            details = "DOP San Marzano • Buffalo Mozzarella",
            quantity = 1,
            lineTotal = 16.50,
          ),
          OrderSummaryItem(
            name = "Garlic Herb Dough Knots",
            details = "6 pieces • Warm Marinara Dip",
            quantity = 1,
            lineTotal = 8.50,
          ),
        ),
    )

  val defaultPastOrders: List<TrackedOrder> =
    listOf(
      TrackedOrder(
        orderNumber = "#PZB-87102",
        etaWindow = "Delivered Hot • 7:42 PM",
        etaDetail = "Delivered in 27 mins • Thermal Vault 148°F",
        statusBadge = "Delivered",
        heroHeadline = "Delivered Hot & Crispy from Oak-Fired Brick Oven #02.",
        currentStepIndex = 4,
        placedAtLabel = "Yesterday • 7:15 PM",
        deliveryWindowLabel = "7:42 PM",
        subtotal = 45.50,
        promoDiscount = 9.10,
        deliveryFee = 0.0,
        tax = 3.64,
        totalPaid = 40.04,
        paymentMethod = "Razorpay UPI (alex@okaxis)",
        address = "742 Evergreen Terr, Apt 4B",
        deliveryNote = "Leave at front door. Intercom code: #4902",
        courierName = "Marco Valenti",
        courierRating = 4.96,
        courierVehicle = "Vespa E-Scooter • 148°F Thermal Vault",
        courierHint = "Delivered in 27 mins with zero crust steam.",
        items =
          listOf(
            OrderSummaryItem(
              name = "Hot Honey Cupped Pepperoni",
              details = "12\" Medium • Mike's Hot Honey • Basil",
              quantity = 1,
              lineTotal = 20.50,
            ),
            OrderSummaryItem(
              name = "San Marzano Margherita",
              details = "12\" Medium • Buffalo Mozzarella",
              quantity = 1,
              lineTotal = 16.50,
            ),
            OrderSummaryItem(
              name = "Garlic Herb Dough Knots",
              details = "6 pieces • Warm Marinara Dip",
              quantity = 1,
              lineTotal = 8.50,
            ),
          ),
        isCompleted = true,
      ),
      TrackedOrder(
        orderNumber = "#PZB-84920",
        etaWindow = "Delivered Nov 21",
        etaDetail = "Delivered in 25 mins • Crispness rated 5.0",
        statusBadge = "Delivered",
        heroHeadline = "Delivered hot from Oak-Fired Brick Oven #01.",
        currentStepIndex = 4,
        placedAtLabel = "Nov 21 • 6:48 PM",
        deliveryWindowLabel = "7:15 PM",
        subtotal = 37.50,
        promoDiscount = 0.0,
        deliveryFee = 0.0,
        tax = 3.00,
        totalPaid = 40.50,
        paymentMethod = "Apple Pay",
        address = "742 Evergreen Terr, Apt 4B",
        deliveryNote = "Leave on stone bench.",
        courierName = "Elena Rossi",
        courierRating = 4.98,
        courierVehicle = "E-Cargo Bike • Thermal Bag",
        courierHint = "Order completed.",
        items =
          listOf(
            OrderSummaryItem(
              name = "Wild Truffle & Roasted Shiitake",
              details = "12\" Medium • Classic Neapolitan Leopard",
              quantity = 1,
              lineTotal = 21.00,
            ),
            OrderSummaryItem(
              name = "San Marzano Margherita",
              details = "12\" Medium • Fresh Basil",
              quantity = 1,
              lineTotal = 16.50,
            ),
          ),
        isCompleted = true,
      ),
      TrackedOrder(
        orderNumber = "#PZB-82190",
        etaWindow = "Refunded Nov 14",
        etaDetail = "100% Reimbursed via Razorpay UPI",
        statusBadge = "Cancelled & Refunded",
        heroHeadline = "Cancelled prior to dough stretch — full refund completed.",
        currentStepIndex = 0,
        placedAtLabel = "Nov 14 • 8:05 PM",
        deliveryWindowLabel = "Cancelled at 8:07 PM",
        subtotal = 45.50,
        promoDiscount = 9.10,
        deliveryFee = 0.0,
        tax = 3.64,
        totalPaid = 40.04,
        paymentMethod = "Razorpay UPI (alex@okaxis)",
        address = "1200 Artisan Way, Suite 300",
        deliveryNote = "Customer cancelled before oven prep.",
        courierName = "Unassigned",
        courierRating = 5.0,
        courierVehicle = "Cancelled before dispatch",
        courierHint = "Full refund settled to alex@okaxis.",
        items =
          listOf(
            OrderSummaryItem(
              name = "Diavola Calabrese & Nduja",
              details = "12\" Medium • Thin & Crispy Roman",
              quantity = 1,
              lineTotal = 19.50,
            ),
            OrderSummaryItem(
              name = "San Marzano Margherita",
              details = "12\" Medium • Buffalo Mozzarella",
              quantity = 1,
              lineTotal = 16.50,
            ),
            OrderSummaryItem(
              name = "Garlic Herb Dough Knots",
              details = "6 pieces • Marinara Dip",
              quantity = 1,
              lineTotal = 9.50,
            ),
          ),
        isCompleted = false,
        isCancelled = true,
        refundReference = "rfnd_91823910",
        cancellationReason = "Requested address change prior to dough stretching",
      ),
    )

  val defaultVaultUpis: List<VaultUpiItem> =
    listOf(
      VaultUpiItem(
        id = "upi_1",
        vpa = "alex@okaxis",
        bankLabel = "Google Pay • Axis Bank",
        isVerified = true,
        isDefault = true,
      ),
      VaultUpiItem(
        id = "upi_2",
        vpa = "alex.rivera@okhdfcbank",
        bankLabel = "HDFC UPI • Instant Auto-Debit",
        isVerified = true,
        isDefault = false,
      ),
    )

  val defaultVaultCards: List<VaultCardItem> =
    listOf(
      VaultCardItem(
        id = "card_1",
        brand = "Visa",
        lastFour = "4821",
        expiry = "08/28",
        nickname = "Personal Sapphire",
        isDefault = false,
      ),
      VaultCardItem(
        id = "card_2",
        brand = "Mastercard",
        lastFour = "1092",
        expiry = "11/27",
        nickname = "Studio Corporate",
        isDefault = false,
      ),
    )

  val defaultHearthPerks: List<HearthPerkItem> =
    listOf(
      HearthPerkItem(
        id = "perk_priority",
        title = "Priority 850°F Brick-Oven Firing",
        subtitle = "Skip peak Friday queue (+6 mins faster bake)",
        badgeLabel = "ACTIVE TIER PERK",
        pointsRequired = 0,
        isClaimed = true,
      ),
      HearthPerkItem(
        id = "perk_knots",
        title = "Complimentary Garlic Herb Knots",
        subtitle = "6 hand-tied sourdough knots on any pizza order",
        badgeLabel = "500 EMBERS",
        pointsRequired = 500,
        isClaimed = false,
      ),
      HearthPerkItem(
        id = "perk_bday",
        title = "Birthday Artisanal Margherita Pass",
        subtitle = "Valid throughout October • San Marzano 12\"",
        badgeLabel = "MEMBER GIFT",
        pointsRequired = 0,
        isClaimed = false,
      ),
    )

  val bakeHouseRewards: List<HearthRewardItem> =
    listOf(
      HearthRewardItem(
        id = "reward_margherita",
        title = "San Marzano Margherita",
        subtitle = "12\" Wood-Fired Classic",
        pointsCost = 1500,
        imageUrl = MARGHERITA_URL,
        fallbackResId = R.drawable.img_pizza_margherita_1795872894103,
        menuItemId = "margherita",
      ),
      HearthRewardItem(
        id = "reward_knots",
        title = "Truffle Garlic Knots",
        subtitle = "6 pcs • Marinara Dip",
        pointsCost = 800,
        imageUrl = GARLIC_KNOTS_URL,
        fallbackResId = R.drawable.img_garlic_knots_1795872894878,
        menuItemId = "garlic_herb_knots",
      ),
      HearthRewardItem(
        id = "reward_tiramisu",
        title = "Tiramisu Al Forno",
        subtitle = "Espresso Mascarpone Dolci",
        pointsCost = 950,
        imageUrl = TIRAMISU_URL,
        fallbackResId = R.drawable.img_garlic_knots_1795872894878,
        menuItemId = "tiramisu_al_forno",
      ),
      HearthRewardItem(
        id = "reward_evoo",
        title = "Single Estate EVOO",
        subtitle = "500ml Sicilian Harvest Tin",
        pointsCost = 2200,
        imageUrl = EVOO_REWARD_URL,
        fallbackResId = R.drawable.img_pizza_truffle_1795872895656,
        menuItemId = null,
      ),
    )

  val defaultLoyaltyActivity: List<LoyaltyActivityItem> =
    listOf(
      LoyaltyActivityItem(
        id = "act_1",
        title = "Order #PZB-87102 Earned Embers",
        dateLabel = "Yesterday • 7:42 PM",
        pointsDelta = 400,
      ),
      LoyaltyActivityItem(
        id = "act_2",
        title = "Order #PZB-84920 Truffle Feast",
        dateLabel = "Nov 21 • 7:15 PM",
        pointsDelta = 405,
      ),
      LoyaltyActivityItem(
        id = "act_3",
        title = "Redeemed Complimentary Truffle Dip",
        dateLabel = "Nov 10 • 6:30 PM",
        pointsDelta = -250,
      ),
      LoyaltyActivityItem(
        id = "act_4",
        title = "Gold Tier Milestone Bonus",
        dateLabel = "Nov 02 • Account Sync",
        pointsDelta = 250,
      ),
    )
}
