package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabCustomerRelationsContactStateTest
        extends AbstractClosedStringEnumTest<GitLabCustomerRelationsContactState> {

    GitLabCustomerRelationsContactStateTest() {
        super(
                GitLabCustomerRelationsContactState.class,
                GitLabCustomerRelationsContactState::of,
                GitLabCustomerRelationsContactState::value,
                "unknown-value");
    }
}
