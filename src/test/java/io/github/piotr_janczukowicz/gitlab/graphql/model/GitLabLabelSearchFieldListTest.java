package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabLabelSearchFieldListTest extends AbstractClosedStringEnumTest<GitLabLabelSearchFieldList> {

    GitLabLabelSearchFieldListTest() {
        super(
                GitLabLabelSearchFieldList.class,
                GitLabLabelSearchFieldList::of,
                GitLabLabelSearchFieldList::value,
                "unknown-value");
    }
}
