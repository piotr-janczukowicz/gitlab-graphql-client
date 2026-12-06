package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagesCleanupKeepDuplicatedPackageFilesEnum;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPackagesCleanupPolicySelectorImplTest {

    private static final String RESPONSE = "{" + "\"deleteGenericPackagesNotDownloadedInDays\":1" + ","
            + "\"keepNDuplicatedPackageFiles\":\"ALL_PACKAGE_FILES\"" + "," + "\"nextRunAt\":\"2024-05-01T10:15:30Z\""
            + "}";

    private static List<Object> readWithArguments(final GitLabPackagesCleanupPolicySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.deleteGenericPackagesNotDownloadedInDays());
        values.add(selector.keepNDuplicatedPackageFiles());
        values.add(selector.nextRunAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPackagesCleanupPolicySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPackagesCleanupPolicySelectorImpl::new,
                GitLabPackagesCleanupPolicySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1,
                        GitLabPackagesCleanupKeepDuplicatedPackageFilesEnum.ALL_PACKAGE_FILES,
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
