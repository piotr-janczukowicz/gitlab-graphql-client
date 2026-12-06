package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabComplianceStandardsAdherenceStandardTest
        extends AbstractOpenStringEnumTest<GitLabComplianceStandardsAdherenceStandard> {

    GitLabComplianceStandardsAdherenceStandardTest() {
        super(
                GitLabComplianceStandardsAdherenceStandard.class,
                GitLabComplianceStandardsAdherenceStandard::of,
                GitLabComplianceStandardsAdherenceStandard::value,
                "unknown-value",
                GitLabComplianceStandardsAdherenceStandard.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitLabComplianceStandardsAdherenceStandard.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
