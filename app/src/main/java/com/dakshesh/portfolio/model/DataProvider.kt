package com.dakshesh.portfolio.model

import com.dakshesh.portfolio.R

object DataProvider {

    fun getProducts(): List<Product> = listOf(
        Product(
            id = 1,
            name = "Retainful",
            tagline = "Cart Recovery & Email Marketing",
            description = "Automated cart recovery emails, order follow-ups, and customer retention for WooCommerce & Shopify stores. Designed high-converting landing pages with technical SEO and schema markup.",
            url = "https://www.retainful.com/",
            category = "Email Marketing",
            users = "50,000+ Users",
            colorRes = R.color.product_retainful,
            initial = "R"
        ),
        Product(
            id = 2,
            name = "FlyCart",
            tagline = "WooCommerce Discounts & Pricing",
            description = "Advanced discount rules and dynamic pricing for WooCommerce. Built multi-channel campaign assets including PPC banners, landing pages, and onsite creatives with custom CSS.",
            url = "https://www.flycart.org/",
            category = "E-Commerce",
            users = "50,000+ Users",
            colorRes = R.color.product_flycart,
            initial = "F"
        ),
        Product(
            id = 3,
            name = "UpsellWP",
            tagline = "WooCommerce Upsell & Cross-sell",
            description = "Smart upsell and cross-sell offers for WooCommerce. Created design system handoff, A/B testing assets, and performance-optimized pages to boost conversions.",
            url = "https://upsellwp.com/",
            category = "Sales Optimization",
            users = "50,000+ Users",
            colorRes = R.color.product_upsellwp,
            initial = "U"
        ),
        Product(
            id = 4,
            name = "WPLoyalty",
            tagline = "WooCommerce Points & Rewards",
            description = "Loyalty points and rewards program for WooCommerce customers. Designed email templates with custom CSS, social media creatives, and structured schema markup pages.",
            url = "https://wployalty.net/",
            category = "Customer Loyalty",
            users = "50,000+ Users",
            colorRes = R.color.product_wployalty,
            initial = "W"
        ),
        Product(
            id = 5,
            name = "Yuko",
            tagline = "Modern Support & Helpdesk",
            description = "Customer support and helpdesk solution. Supported website wireframing, UX improvements, and brand consistency initiatives with high-converting landing page designs.",
            url = "https://yuko.so/",
            category = "Support",
            users = "50,000+ Users",
            colorRes = R.color.product_yuko,
            initial = "Y"
        ),
        Product(
            id = 6,
            name = "Spark Editor",
            tagline = "Visual Email Builder",
            description = "Drag-and-drop visual email editor for marketers. Designed dynamic banner ads, email templates, and landing pages optimized with performance best practices.",
            url = "https://sparkeditor.com/",
            category = "Email Builder",
            users = "50,000+ Users",
            colorRes = R.color.product_spark,
            initial = "S"
        )
    )

    fun getProjects(): List<Project> = listOf(
        Project(
            id = 1,
            name = "DesignLock",
            type = "WordPress Plugin",
            description = "An official WordPress plugin approved by the WordPress.org team. DesignLock helps designers and developers protect their design work directly within WordPress environments.",
            mainUrl = "https://wordpress.org/plugins/designlock/",
            websiteUrl = null,
            colorRes = R.color.project_wp,
            initial = "D",
            icon = "WP"
        ),
        Project(
            id = 2,
            name = "EEAT Analyser",
            type = "Chrome Extension",
            description = "A Chrome extension that analyses the Experience, Expertise, Authoritativeness, and Trustworthiness (E-E-A-T) signals of any webpage — perfect for SEO audits and content quality checks.",
            mainUrl = "https://chromewebstore.google.com/detail/eeat-analyser/ldhaoobdlocnaoknklohifccadobkpgj",
            websiteUrl = "https://eeatanalyser.netlify.app/",
            colorRes = R.color.project_chrome1,
            initial = "E",
            icon = "EXT"
        ),
        Project(
            id = 3,
            name = "Image Size Inspector",
            type = "Chrome Extension",
            description = "A powerful Chrome extension (v2.0) that instantly inspects image dimensions, file sizes, and formats on any webpage. Essential tool for web performance optimization.",
            mainUrl = "https://chromewebstore.google.com/detail/image-size-inspector-v20/phoihlnjkbbigjgncmfjjodcbkinlihk",
            websiteUrl = "https://imageinspect.netlify.app/",
            colorRes = R.color.project_chrome2,
            initial = "I",
            icon = "EXT"
        ),
        Project(
            id = 4,
            name = "Spacing Inspector",
            type = "Chrome Extension",
            description = "A Chrome extension for visually inspecting spacing, margins, padding, and layout measurements on any webpage — a must-have tool for pixel-perfect UI development.",
            mainUrl = "https://chromewebstore.google.com/detail/spacing-inspector/ppnnhboeiefjhloholfbahddldadcjmk",
            websiteUrl = "https://spacinginspector.netlify.app/",
            colorRes = R.color.project_chrome3,
            initial = "S",
            icon = "EXT"
        )
    )

    fun getSkills(): List<Skill> = listOf(
        Skill("Multi-Channel Campaign Design", "Design"),
        Skill("Landing Page Design", "Design"),
        Skill("Email Template Design", "Design"),
        Skill("Banner Ads (Static & Dynamic)", "Design"),
        Skill("Social Media Creatives", "Design"),
        Skill("Print Collateral & Signage", "Design"),
        Skill("A/B Testing", "Strategy"),
        Skill("Wireframing", "UX"),
        Skill("UX Design", "UX"),
        Skill("Visual Design", "Design"),
        Skill("Responsive Design", "Development"),
        Skill("Design Systems", "UX"),
        Skill("Information Architecture", "UX"),
        Skill("Technical SEO", "Strategy"),
        Skill("Schema Markup", "Development"),
        Skill("Performance Optimization", "Development"),
        Skill("WordPress CMS", "Development"),
        Skill("React", "Development"),
        Skill("Figma", "Tools"),
        Skill("Elementor", "Tools"),
        Skill("Ahrefs", "Tools"),
        Skill("HTML", "Development"),
        Skill("CSS", "Development"),
        Skill("JavaScript", "Development")
    )
}
