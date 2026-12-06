package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCdApplicationLinkTypeTest extends AbstractOpenStringEnumTest<GitLabCdApplicationLinkType> {

    GitLabCdApplicationLinkTypeTest() {
        super(
                GitLabCdApplicationLinkType.class,
                GitLabCdApplicationLinkType::of,
                GitLabCdApplicationLinkType::value,
                "unknown-value",
                GitLabCdApplicationLinkType.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitLabCdApplicationLinkType.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
