package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOncallRotationActivePeriodInputTypeTest {

    @Test
    void constructor_shouldRefuseNull_whenStartTimeIsNull() {
        final GitLabOncallRotationActivePeriodInputTypeBuilder builder =
                GitLabOncallRotationActivePeriodInputTypeBuilder.builder(
                                ModelCatalogFixtures.oncallRotationActivePeriodInputType())
                        .startTime(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("startTime");
    }

    @Test
    void constructor_shouldRefuseNull_whenEndTimeIsNull() {
        final GitLabOncallRotationActivePeriodInputTypeBuilder builder =
                GitLabOncallRotationActivePeriodInputTypeBuilder.builder(
                                ModelCatalogFixtures.oncallRotationActivePeriodInputType())
                        .endTime(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("endTime");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabOncallRotationActivePeriodInputType input =
                GitLabOncallRotationActivePeriodInputTypeBuilder.builder()
                        .startTime("x")
                        .endTime("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("startTime", "x"), entry("endTime", "x"));
    }
}
