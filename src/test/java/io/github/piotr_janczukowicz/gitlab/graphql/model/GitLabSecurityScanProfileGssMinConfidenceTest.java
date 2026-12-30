package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityScanProfileGssMinConfidenceTest
        extends AbstractOpenStringEnumTest<GitLabSecurityScanProfileGssMinConfidence> {

    GitLabSecurityScanProfileGssMinConfidenceTest() {
        super(
                GitLabSecurityScanProfileGssMinConfidence.class,
                GitLabSecurityScanProfileGssMinConfidence::of,
                GitLabSecurityScanProfileGssMinConfidence::value,
                "unknown-value",
                GitLabSecurityScanProfileGssMinConfidence.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitLabSecurityScanProfileGssMinConfidence.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
