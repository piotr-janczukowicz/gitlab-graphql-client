package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCustomFieldTypeTest extends AbstractOpenStringEnumTest<GitLabCustomFieldType> {

    GitLabCustomFieldTypeTest() {
        super(
                GitLabCustomFieldType.class,
                GitLabCustomFieldType::of,
                GitLabCustomFieldType::value,
                "unknown-value",
                GitLabCustomFieldType.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitLabCustomFieldType.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
