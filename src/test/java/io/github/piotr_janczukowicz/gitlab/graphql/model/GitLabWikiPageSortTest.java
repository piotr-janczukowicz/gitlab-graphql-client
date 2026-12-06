package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabWikiPageSortTest extends AbstractClosedStringEnumTest<GitLabWikiPageSort> {

    GitLabWikiPageSortTest() {
        super(GitLabWikiPageSort.class, GitLabWikiPageSort::of, GitLabWikiPageSort::value, "unknown-value");
    }
}
