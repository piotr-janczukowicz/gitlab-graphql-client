package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabApiFuzzingScanModeTest extends AbstractOpenStringEnumTest<GitLabApiFuzzingScanMode> {

    GitLabApiFuzzingScanModeTest() {
        super(
                GitLabApiFuzzingScanMode.class,
                GitLabApiFuzzingScanMode::of,
                GitLabApiFuzzingScanMode::value,
                "unknown-value",
                GitLabApiFuzzingScanMode.UNRECOGNIZED);
    }
}
