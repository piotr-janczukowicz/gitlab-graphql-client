package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOncallRotationLengthInputTypeTest {

    @Test
    void constructor_shouldRefuseNull_whenLengthIsNull() {
        final GitLabOncallRotationLengthInputTypeBuilder builder = GitLabOncallRotationLengthInputTypeBuilder.builder(
                        ModelCatalogFixtures.oncallRotationLengthInputType())
                .length(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("length");
    }

    @Test
    void constructor_shouldRefuseNull_whenUnitIsNull() {
        final GitLabOncallRotationLengthInputTypeBuilder builder = GitLabOncallRotationLengthInputTypeBuilder.builder(
                        ModelCatalogFixtures.oncallRotationLengthInputType())
                .unit(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("unit");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabOncallRotationLengthInputType input = GitLabOncallRotationLengthInputTypeBuilder.builder()
                .length(1)
                .unit(GitLabOncallRotationUnitEnum.HOURS)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("length", 1), entry("unit", "HOURS"));
    }
}
