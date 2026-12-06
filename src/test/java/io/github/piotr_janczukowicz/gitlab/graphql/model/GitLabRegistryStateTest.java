package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabRegistryStateTest extends AbstractOpenStringEnumTest<GitLabRegistryState> {

    GitLabRegistryStateTest() {
        super(
                GitLabRegistryState.class,
                GitLabRegistryState::of,
                GitLabRegistryState::value,
                "unknown-value",
                GitLabRegistryState.UNRECOGNIZED);
    }
}
