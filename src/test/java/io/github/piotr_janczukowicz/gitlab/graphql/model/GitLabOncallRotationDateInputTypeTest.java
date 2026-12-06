package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOncallRotationDateInputTypeTest {

    @Test
    void constructor_shouldRefuseNull_whenDateIsNull() {
        final GitLabOncallRotationDateInputTypeBuilder builder = GitLabOncallRotationDateInputTypeBuilder.builder(
                        ModelCatalogFixtures.oncallRotationDateInputType())
                .date(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("date");
    }

    @Test
    void constructor_shouldRefuseNull_whenTimeIsNull() {
        final GitLabOncallRotationDateInputTypeBuilder builder = GitLabOncallRotationDateInputTypeBuilder.builder(
                        ModelCatalogFixtures.oncallRotationDateInputType())
                .time(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("time");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabOncallRotationDateInputType input = GitLabOncallRotationDateInputTypeBuilder.builder()
                .date("x")
                .time("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("date", "x"), entry("time", "x"));
    }
}
