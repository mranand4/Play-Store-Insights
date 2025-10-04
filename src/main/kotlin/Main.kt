package com.shivansh

import com.shivansh.scrapper.Scrapper

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    val scrapper = Scrapper()
    scrapper.start()

    /**
     * problem: what happens when we start scrapping non dress up games?
     * scrape
     *
     * search for keywords in title
     * fashion, dress, makeup, make, life
     */

    /**
     * 1. initial search
     * finds all the listings on the search page,
     * puts them into queue,
     * assuming those listings are unique
     *
     * 2. nested search
     * for each queue element,
     * scrape page,
     * get related urls, push to queue only if criteria matches and not seen already
     *
     * 3. data structures
     * queue - for storing urls to be searched
     * set - for storing urls which have already been searched
     * list - storing listing
     */
}