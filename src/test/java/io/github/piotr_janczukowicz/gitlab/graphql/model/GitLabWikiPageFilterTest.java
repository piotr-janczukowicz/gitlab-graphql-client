package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabWikiPageFilterTest extends AbstractClosedStringEnumTest<GitLabWikiPageFilter> {

    GitLabWikiPageFilterTest() {
        super(GitLabWikiPageFilter.class, GitLabWikiPageFilter::of, GitLabWikiPageFilter::value, "unknown-value");
    }
}
