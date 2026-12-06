package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectComplianceRequirementStatusOrderByTest
        extends AbstractClosedStringEnumTest<GitLabProjectComplianceRequirementStatusOrderBy> {

    GitLabProjectComplianceRequirementStatusOrderByTest() {
        super(
                GitLabProjectComplianceRequirementStatusOrderBy.class,
                GitLabProjectComplianceRequirementStatusOrderBy::of,
                GitLabProjectComplianceRequirementStatusOrderBy::value,
                "unknown-value");
    }
}
