package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabSastUiComponentSizeTest extends AbstractOpenStringEnumTest<GitLabSastUiComponentSize> {

    GitLabSastUiComponentSizeTest() {
        super(
                GitLabSastUiComponentSize.class,
                GitLabSastUiComponentSize::of,
                GitLabSastUiComponentSize::value,
                "unknown-value",
                GitLabSastUiComponentSize.UNRECOGNIZED);
    }
}
