package com.nhahang.dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

import com.nhahang.model.AdminInformation;
import com.nhahang.model.UserInformation;
import com.nhahang.util.DBConnection;

public class UserDAO {
    //UserDAO(){};

    public AdminInformation authenticateUserAdmin(String username, String password){
        String sqlCommand = """
                            SELECT id, username, password, fullname, birthday, phonenumber, rolename
                            FROM Users 
                            WHERE username = ? and password = ?""";
        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            statement.setString(1, username);
            statement.setString(2, password);
            ResultSet result = statement.executeQuery();
            AdminInformation user = null;
            if(result.next()){
                user = new AdminInformation(result.getInt("id"),
                                            result.getString("username"),
                                            result.getString("password"),
                                            result.getString("fullname"),
                                            result.getDate("birthday").toLocalDate(),
                                            result.getString("phonenumber"),
                                            result.getString("rolename"));
            }
            return user;
        } catch(SQLException e){    
            System.out.println("Loi dang nhap tai khoan: " + e.getMessage());
        } catch(ClassNotFoundException e){
            System.out.println("Loi dang nhap tai khoan: " + e.getMessage());
        }
        return null;
    }

    // UC1
    public UserInformation authenticateUser(String username, String password){
        String sqlCommand = """
                            SELECT * FROM Users 
                            LEFT JOIN StaffRole 
                            ON Users.id = StaffRole.id
                            LEFT JOIN StaffStatus
                            ON Users.id = StaffStatus.id
                            WHERE Users.username = ? and Users.password = ?""";
        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            statement.setString(1, username);
            statement.setString(2, password);
            ResultSet result = statement.executeQuery();
            UserInformation user = null;
            if(result.next()){
                java.sql.Date lastCheckinDateSql = result.getDate("last_checkin_date");
                LocalDate lastCheckinDate = lastCheckinDateSql != null ? lastCheckinDateSql.toLocalDate() : null;
                user = new UserInformation(result.getInt("id"),
                                           result.getString("username"),
                                           result.getString("password"),
                                           result.getString("fullname"),
                                           result.getDate("birthday").toLocalDate(),
                                           result.getString("phonenumber"),
                                           result.getBigDecimal("salary"),
                                           result.getInt("workingdaynumber"),
                                           lastCheckinDate,
                                           result.getString("rolename"),
                                            result.getString("roletype"),
                                            result.getString("status"),
                                            result.getString("workingstatus"));
            }
            return user;
        } catch(SQLException e){    
            System.out.println("Loi dang nhap tai khoan: " + e.getMessage());
        } catch(ClassNotFoundException e){
            System.out.println("Loi dang nhap tai khoan: " + e.getMessage());
        }
        return null;
    }

    // UC1
    public UserInformation authenticateUser(String username){
        String sqlCommand = """
                            SELECT * FROM Users
                            LEFT JOIN StaffRole
                            ON Users.id = StaffRole.id
                            LEFT JOIN StaffStatus
                            ON Users.id = StaffStatus.id
                            WHERE Users.username = ?""";
        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            statement.setString(1, username);
            ResultSet result = statement.executeQuery();
            UserInformation user = null;
            if(result.next()){
                java.sql.Date lastCheckinDateSql = result.getDate("last_checkin_date");
                LocalDate lastCheckinDate = lastCheckinDateSql != null ? lastCheckinDateSql.toLocalDate() : null;
                user = new UserInformation(result.getInt("id"),
                                           result.getString("username"),
                                           result.getString("password"),
                                           result.getString("fullname"),
                                           result.getDate("birthday").toLocalDate(),
                                           result.getString("phonenumber"),
                                           result.getBigDecimal("salary"),
                                           result.getInt("workingdaynumber"),
                                           lastCheckinDate,
                                           result.getString("rolename"),
                                            result.getString("roletype"),
                                            result.getString("status"),
                                            result.getString("workingstatus"));
            }
            return user;
        } catch(SQLException e){    
            System.out.println("Loi dang nhap tai khoan: " + e.getMessage());
        } catch(ClassNotFoundException e){
            System.out.println("Loi dang nhap tai khoan: " + e.getMessage());
        }
        return null;
    }

    // UC2
    public boolean isUserNameExisted(String username){
        String sqlCommand = "SELECT id FROM Users WHERE username = ?";
        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            
            statement.setString(1, username);

            ResultSet result = statement.executeQuery();
            return result.next();

        } catch(SQLException e){
            System.out.println("Lỗi: " + e.getMessage());
            e.printStackTrace();
        } catch(ClassNotFoundException e){
            System.out.println("Lỗi: " + e.getMessage());
        }
        return false;
    }

    // UC2
    public boolean isUserPhoneNumberExisted(String phonenumber){
        String sqlCommand = "SELECT id FROM Users WHERE phonenumber = ?";
        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            
            statement.setString(1, phonenumber);

            ResultSet result = statement.executeQuery();
            return result.next();

        } catch(SQLException e){
            System.out.println("Lỗi: " + e.getMessage());
            e.printStackTrace();
        } catch(ClassNotFoundException e){
            System.out.println("Lỗi: " + e.getMessage());
        }
        return false;
    }

    // UC2
    public static boolean isAccountActive(Integer id){
        String sqlCommand = "SELECT workingstatus FROM StaffStatus WHERE id = ?";
        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            
            statement.setInt(1, id);

            ResultSet result = statement.executeQuery();
            if(result.next()){
                return "ACTIVE".equals(result.getString("workingstatus"));
            };

        } catch(SQLException e){
            System.out.println("Lỗi: " + e.getMessage());
            e.printStackTrace();
        } catch(ClassNotFoundException e){
            System.out.println("Lỗi: " + e.getMessage());
        }
        return false;
    }

    // UC2
    public boolean registerUser(String username, String password, String fullname, LocalDate birthday, String phonenumber){
        if(isUserNameExisted(username)){
            System.out.println("Username da ton tai.");
            return false;
        }
        if(isUserPhoneNumberExisted(phonenumber)){
            System.out.println("Phonenumber da ton tai.");
            return false;
        }

        String sqlUser = """
                            INSERT INTO Users (username, password, fullname, birthday, phonenumber) 
                            VALUES (?, ?, ?, ?, ?)""";
        String sqlRole = "INSERT INTO StaffRole (id, roletype) VALUES (?, NULL)";
        String sqlStatus = "INSERT INTO StaffStatus (id, status, workingstatus) VALUES(?, ?, ?)";

        try(Connection conn = DBConnection.getConnection()){
            conn.setAutoCommit(false);

            try(PreparedStatement st1 = conn.prepareStatement(sqlUser, PreparedStatement.RETURN_GENERATED_KEYS)){
                st1.setString(1, username);
                st1.setString(2, password);
                st1.setString(3, fullname);
                st1.setDate(4, java.sql.Date.valueOf(birthday));
                st1.setString(5, phonenumber);

                int affectedRows = st1.executeUpdate();
                if(affectedRows == 0){
                    conn.rollback();
                    return false;
                }

                int newId = 0;
                try(ResultSet generatedKeys = st1.getGeneratedKeys()){
                    if(generatedKeys.next()){
                        newId = generatedKeys.getInt(1);
                    } 
                    else{
                        conn.rollback();
                        return false;
                    }
                } catch(SQLException e){
                    System.out.println("Loi: " + e.getMessage());
                }

                try(PreparedStatement st2 = conn.prepareStatement(sqlRole)){
                    st2.setInt(1, newId);
                    st2.executeUpdate();
                } catch(SQLException e){
                    System.out.println("Loi: " + e.getMessage());
                }

                try(PreparedStatement st3 = conn.prepareStatement(sqlStatus)){
                    st3.setInt(1, newId);
                    st3.setString(2, "OFFLINE");
                    st3.setString(3, "INACTIVE");
                    st3.executeUpdate();
                }

                conn.commit();
                return true;

            } catch(SQLException e){
                conn.rollback();
                System.out.println("Loi: " + e.getMessage());
            }
        } catch(SQLException | ClassNotFoundException e){
            System.out.println("Loi: " + e.getMessage());
        }

        return false;
    }

    // UC2
    public boolean registerUserAdmin(String username, String password, String fullname, LocalDate birthday, String phonenumber){
        if(isUserNameExisted(username)){
            System.out.println("Username da ton tai.");
            return false;
        }
        if(isUserPhoneNumberExisted(phonenumber)){
            System.out.println("Phonenumber da ton tai.");
            return false;
        }

        String sqlUser = """
                            INSERT INTO Users (username, password, fullname, birthday, phonenumber, rolename) 
                            VALUES (?, ?, ?, ?, ?, "Admin")""";
        String sqlStatus = "INSERT INTO StaffStatus (id, status, workingstatus) VALUES(?, ?, ?)";

        try(Connection conn = DBConnection.getConnection()){
            conn.setAutoCommit(false);

            try(PreparedStatement st1 = conn.prepareStatement(sqlUser, PreparedStatement.RETURN_GENERATED_KEYS)){
                st1.setString(1, username);
                st1.setString(2, password);
                st1.setString(3, fullname);
                st1.setDate(4, java.sql.Date.valueOf(birthday));
                st1.setString(5, phonenumber);

                int affectedRows = st1.executeUpdate();
                if(affectedRows == 0){
                    conn.rollback();
                    return false;
                }

                int newId = 0;
                try(ResultSet generatedKeys = st1.getGeneratedKeys()){
                    if(generatedKeys.next()){
                        newId = generatedKeys.getInt(1);
                    } 
                    else{
                        conn.rollback();
                        return false;
                    }
                } catch(SQLException e){
                    System.out.println("Loi: " + e.getMessage());
                }

                try(PreparedStatement st3 = conn.prepareStatement(sqlStatus)){
                    st3.setInt(1, newId);
                    st3.setString(2, "OFFLINE");
                    st3.setString(3, "ACTIVE");
                    st3.executeUpdate();
                }

                conn.commit();
                return true;

            } catch(SQLException e){
                conn.rollback();
                System.out.println("Loi: " + e.getMessage());
            }
        } catch(SQLException | ClassNotFoundException e){
            System.out.println("Loi: " + e.getMessage());
        }

        return false;
    }

    // UC3: Read
    public ArrayList<UserInformation> getAllUsers(){
        ArrayList<UserInformation> userList = new ArrayList<>();
        String sqlCommand = """
                                SELECT * FROM Users 
                                LEFT JOIN StaffRole 
                                ON Users.id = StaffRole.id
                                LEFT JOIN StaffStatus
                                ON Users.id = StaffStatus.id""";

        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            ResultSet result = statement.executeQuery();

            while(result.next()){
                java.sql.Date lastCheckinDateSql = result.getDate("last_checkin_date");
                LocalDate lastCheckinDate = lastCheckinDateSql != null ? lastCheckinDateSql.toLocalDate() : null;
                userList.add(new UserInformation(result.getInt("id"),
                                                result.getString("username"),
                                                result.getString("password"),
                                                result.getString("fullname"),
                                                result.getDate("birthday").toLocalDate(),
                                                result.getString("phonenumber"),
                                                result.getBigDecimal("salary"),
                                                result.getInt("workingdaynumber"),
                                                lastCheckinDate,
                                                result.getString("rolename"),
                                                result.getString("roletype"),
                                                result.getString("status"),
                                                result.getString("workingstatus")));
            }
        } catch(SQLException e){
            System.out.println("Loi: " + e.getMessage());
            e.printStackTrace();
        } catch(ClassNotFoundException e){
            System.out.println("Loi: " + e.getMessage());
        }
        return userList;
    }

    // UC3: Read
    public ArrayList<UserInformation> getAllUsersExceptAdmin(){
        ArrayList<UserInformation> userList = new ArrayList<>();
        String sqlCommand = """
                            SELECT * FROM Users 
                            LEFT JOIN StaffRole 
                            ON Users.id = StaffRole.id
                            LEFT JOIN StaffStatus
                            ON Users.id = StaffStatus.id
                            WHERE Users.rolename != ?""";

        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            statement.setString(1, "Admin");
            ResultSet result = statement.executeQuery();

            while(result.next()){
                java.sql.Date lastCheckinDateSql = result.getDate("last_checkin_date");
                LocalDate lastCheckinDate = lastCheckinDateSql != null ? lastCheckinDateSql.toLocalDate() : null;
                userList.add(new UserInformation(result.getInt("id"),
                                                result.getString("username"),
                                                result.getString("password"),
                                                result.getString("fullname"),
                                                result.getDate("birthday").toLocalDate(),
                                                result.getString("phonenumber"),
                                                result.getBigDecimal("salary"),
                                                result.getInt("workingdaynumber"),
                                                lastCheckinDate,
                                                result.getString("rolename"),
                                                result.getString("roletype"),
                                                result.getString("status"),
                                                result.getString("workingstatus")));
            }
        } catch(SQLException e){
            System.out.println("Loi: " + e.getMessage());
            e.printStackTrace();
        } catch(ClassNotFoundException e){
            System.out.println("Loi: " + e.getMessage());
        }
        return userList;
    }

    // UC3: Read
    public UserInformation getUser(String username){
        if(username == null || username.trim().isEmpty()){
            System.out.println("Username khong hop le.");
            return null;
        }
        String sqlCommand = """
                                SELECT Users.*, StaffRole.roletype, StaffStatus.status, StaffStatus.workingstatus
                                FROM Users 
                                LEFT JOIN StaffRole 
                                ON Users.id = StaffRole.id
                                LEFT JOIN StaffStatus
                                ON Users.id = StaffStatus.id
                                WHERE Users.username = ?""";

        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            statement.setString(1, username);
            ResultSet result = statement.executeQuery();
            UserInformation user = null;
            if(result.next()){
                java.sql.Date lastCheckinDateSql = result.getDate("last_checkin_date");
                LocalDate lastCheckinDate = lastCheckinDateSql != null ? lastCheckinDateSql.toLocalDate() : null;
                user = new UserInformation(result.getInt("id"),
                                            result.getString("username"),
                                            result.getString("password"),
                                            result.getString("fullname"),
                                            result.getDate("birthday").toLocalDate(),
                                            result.getString("phonenumber"),
                                            result.getBigDecimal("salary"),
                                            result.getInt("workingdaynumber"),
                                            lastCheckinDate,
                                            result.getString("rolename"),
                                            result.getString("roletype"),
                                            result.getString("status"),
                                            result.getString("workingstatus"));
            }
            return user;
        } catch(SQLException e){
            System.out.println("Loi lay thong tin user: " + e.getMessage());
        } catch(ClassNotFoundException e){
            System.out.println("Loi lay thong tin user: " + e.getMessage());
        }
        return null;
    }

    // UC3: Read
    public UserInformation getUser(Integer id){
        String sqlCommand = """
                                SELECT Users.*, StaffRole.roletype, StaffStatus.status, StaffStatus.workingstatus
                                FROM Users
                                LEFT JOIN StaffRole
                                ON Users.id = StaffRole.id
                                LEFT JOIN StaffStatus
                                ON Users.id = StaffStatus.id
                                WHERE USERS.id = ?""";

        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            
            statement.setInt(1, id);

            ResultSet result = statement.executeQuery();
            UserInformation user = null;
            if(result.next()){
                java.sql.Date lastCheckinDateSql = result.getDate("last_checkin_date");
                LocalDate lastCheckinDate = lastCheckinDateSql != null ? lastCheckinDateSql.toLocalDate() : null;
                user = new UserInformation(result.getInt("id"),
                                           result.getString("username"),
                                           result.getString("password"),
                                           result.getString("fullname"),
                                           result.getDate("birthday").toLocalDate(),
                                           result.getString("phonenumber"),
                                           result.getBigDecimal("salary"),
                                           result.getInt("workingdaynumber"),
                                           lastCheckinDate,
                                           result.getString("rolename"),
                                            result.getString("roletype"),
                                            result.getString("status"),
                                            result.getString("workingstatus"));
            }
            return user;

        } catch(SQLException e){
            System.out.println("Loi: " + e.getMessage());
            e.printStackTrace();
        } catch(ClassNotFoundException e){
            System.out.println("Loi: " + e.getMessage());
        }
        return null;
    }

    // UC3: Update
    public boolean updateUserPassword(Integer id, String password, UserInformation user){
        String sqlCommand = "UPDATE Users SET password = ? WHERE id = ? and username = ?";
        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            statement.setString(1, password);
            statement.setInt(2, id);
            statement.setString(3, user.getUserName());

            return statement.executeUpdate() > 0;
        } catch(SQLException e){
            System.out.println("Loi: " + e.getMessage());
            e.printStackTrace();
        } catch(ClassNotFoundException e){
            System.out.println("Loi: " + e.getMessage());
        }
        return false;
    }

    // UC3: Update
    public boolean updateUserWorkingStatus(Integer id, UserInformation user){
        String sqlCommand = "UPDATE StaffStatus SET workingstatus = 'ACTIVE' WHERE id = ?";
        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            statement.setInt(1, id);

            return statement.executeUpdate() > 0;
        } catch(SQLException e){
            System.out.println("Loi: " + e.getMessage());
            e.printStackTrace();
        } catch(ClassNotFoundException e){
            System.out.println("Loi: " + e.getMessage());
        }
        return false;
    }

    // UC3: Update
    public boolean updateUserFullName(String fullname, UserInformation user){
        String sqlCommand = "UPDATE Users SET fullname = ? WHERE username = ? and id = ?";
        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            
            statement.setString(1, fullname);
            statement.setString(2, user.getUserName());
            statement.setInt(3, user.getId());

            return statement.executeUpdate() > 0;

        } catch(SQLException e){
            System.out.println("Loi: " + e.getMessage());
            e.printStackTrace();
        } catch(ClassNotFoundException e){
            System.out.println("Loi: " + e.getMessage());
        }
        return false;
    }

    // UC3: Update
    public boolean updateUserPhoneNumber(String phonenumber, UserInformation user){
        String sqlCommand = "UPDATE Users SET phonenumber = ? WHERE username = ? and id = ?";
        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            
            statement.setString(1, phonenumber);
            statement.setString(2, user.getUserName());
            statement.setInt(3, user.getId());

            return statement.executeUpdate() > 0;

        } catch(SQLException e){
            System.out.println("Loi: " + e.getMessage());
            e.printStackTrace();
        } catch(ClassNotFoundException e){
            System.out.println("Loi: " + e.getMessage());
        }
        return false;
    }

    // UC3: Update
    public boolean updateUserBirthDay(LocalDate  birthday, UserInformation user){
        String sqlCommand = "UPDATE Users SET birthday = ? WHERE username = ? and id = ?";
        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            
            statement.setDate(1, java.sql.Date.valueOf(birthday));     
            statement.setString(2, user.getUserName());
            statement.setInt(3, user.getId());

            return statement.executeUpdate() > 0;

        } catch(SQLException e){
            System.out.println("Loi: " + e.getMessage());
            e.printStackTrace();
        } catch(ClassNotFoundException e){
            System.out.println("Loi: " + e.getMessage());
        }
        return false;
    }

    // UC3: Update
    public boolean updateUserPassword(String password, UserInformation user){
        String sqlCommand = "UPDATE Users SET password = ? WHERE username = ? and id = ?";
        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            
            statement.setString(1, password);
            statement.setString(2, user.getUserName());
            statement.setInt(3, user.getId());

            return statement.executeUpdate() > 0;

        } catch(SQLException e){
            System.out.println("Loi: " + e.getMessage());
            e.printStackTrace();
        } catch(ClassNotFoundException e){
            System.out.println("Loi: " + e.getMessage());
        }
        return false;
    }

    // UC3: Update
    public boolean updateUserRoleName(Integer id, String roletype, UserInformation user){
        String sqlCommand = "UPDATE StaffRole SET roletype = ? WHERE id = ?";
        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            statement.setString(1, roletype);
            statement.setInt(2, id);

            return statement.executeUpdate() > 0;
        } catch(SQLException e){
            System.out.println("Loi: " + e.getMessage());
            e.printStackTrace();
        } catch(ClassNotFoundException e){
            System.out.println("Loi: " + e.getMessage());
        }
        return false;
    }

    // UC3: Delete
    public boolean deleteUserRoleName(Integer id, String roletype, UserInformation user){
        String sqlCommand = "UPDATE StaffRole SET roletype = ? WHERE id = ?";
        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            statement.setString(1, roletype);
            statement.setInt(2, id);

            return statement.executeUpdate() > 0;
        } catch(SQLException e){
            System.out.println("Loi: " + e.getMessage());
            e.printStackTrace();
        } catch(ClassNotFoundException e){
            System.out.println("Loi: " + e.getMessage());
        }
        return false;
    }

    // UC3: Update
    public boolean updateUserSalary(Integer id, BigDecimal salary, UserInformation user){
        String sqlCommand = "UPDATE Users SET salary = ? WHERE id = ?";
        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            statement.setBigDecimal(1, salary);
            statement.setInt(2, id);

            return statement.executeUpdate() > 0;
        } catch(SQLException e){
            System.out.println("Loi: " + e.getMessage());
            e.printStackTrace();
        } catch(ClassNotFoundException e){
            System.out.println("Loi: " + e.getMessage());
        }
        return false;
    }

    // UC3: Update
    public boolean updateUserWorkingDayNumber(UserInformation user){
        String getDateSql = "SELECT last_checkin_date FROM Users WHERE username = ? and id = ?";
        String updateSql = """
                                UPDATE Users 
                                SET workingdaynumber = ?, last_checkin_date = ? 
                                WHERE username = ? and id = ?""";

        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement getDateStmt = conn.prepareStatement(getDateSql);
            getDateStmt.setString(1, user.getUserName());
            getDateStmt.setInt(2, user.getId());
            ResultSet rs = getDateStmt.executeQuery();
            java.sql.Date lastCheckin = null;
            if(rs.next()){
                lastCheckin = rs.getDate("last_checkin_date");
            }
            java.time.LocalDate today = java.time.LocalDate.now();
            if(lastCheckin != null && lastCheckin.toLocalDate().isEqual(today)){
                return false;
            }
            PreparedStatement updateStmt = conn.prepareStatement(updateSql);
            updateStmt.setInt(1, user.getWorkingDayNumber() + 1);
            updateStmt.setDate(2, java.sql.Date.valueOf(today));
            updateStmt.setString(3, user.getUserName());
            updateStmt.setInt(4, user.getId());
            return updateStmt.executeUpdate() > 0;
        } catch(SQLException e){
            System.out.println("Loi: " + e.getMessage());
            e.printStackTrace();
        } catch(ClassNotFoundException e){
            System.out.println("Loi: " + e.getMessage());
        }
        return false;
    }

    // UC3: Delete
    public boolean deleteUser(Integer Id, String username){
        String sqlCommand = "DELETE FROM Users WHERE id = ? and username = ? and rolename = ?";
        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            statement.setInt(1, Id);
            statement.setString(2, username);
            statement.setString(3, "Staff");

            return statement.executeUpdate() > 0;
        } catch(SQLException e){
            System.out.println("Loi: " + e.getMessage());
            e.printStackTrace();
        } catch(ClassNotFoundException e){
            System.out.println("Loi: " + e.getMessage());
        }
        return false;
    }

    // UC3: Update
    public boolean lockUser(Integer Id, String username){
        String sqlCommand = """
                            UPDATE StaffStatus 
                            RIGHT JOIN Users ON StaffStatus.id = Users.id 
                            SET StaffStatus.workingstatus = 'INACTIVE'
                            WHERE Users.id = ? and Users.username = ? and Users.rolename = ?""";

        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            statement.setInt(1, Id);
            statement.setString(2, username);
            statement.setString(3, "Staff");

            return statement.executeUpdate() > 0;
        } catch(SQLException e){
            System.out.println("Loi: " + e.getMessage());
            e.printStackTrace();
        } catch(ClassNotFoundException e){
            System.out.println("Loi: " + e.getMessage());
        }
        return false;
    }

    // UC3: Read
    public boolean getUserRole(Integer Id, String roletype){
        String sqlCommand = """
                            SELECT roletype 
                            FROM StaffRole 
                            JOIN Users ON StaffRole.id = Users.id
                            WHERE StaffRole.id = ?
                            """;
        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            statement.setInt(1, Id);
            ResultSet result = statement.executeQuery();
            try(result){
                if(result.next()){
                    String dbRoleType = result.getString("roletype");
                    return roletype != null && roletype.equals(dbRoleType);
                }
            }
        } catch(SQLException e){
            System.out.println("Loi: " + e.getMessage());
            e.printStackTrace();
        } catch(ClassNotFoundException e){
            System.out.println("Loi: " + e.getMessage());
        }
        return false;
    }

    // Read
    public String getUserHashedPassword(String username){
        String sqlCommand = "SELECT password FROM Users WHERE username = ?";

        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            statement.setString(1, username);
            ResultSet result = statement.executeQuery();
            try(result){
                if(result.next()){
                    return result.getString("password");
                }
            }
        } catch(SQLException e){
            System.out.println("Loi: " + e.getMessage());
            e.printStackTrace();
        } catch(ClassNotFoundException e){
            System.out.println("Loi: " + e.getMessage());
        }
        return null;

    }

    // Read
    public String getUserUserName(String username){
        String sqlCommand = "SELECT username FROM Users WHERE username = ?";

        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            statement.setString(1, username);
            ResultSet result = statement.executeQuery();
            try(result){
                if(result.next()){
                    return result.getString("username");
                }
            }
        } catch(SQLException e){
            System.out.println("Loi: " + e.getMessage());
            e.printStackTrace();
        } catch(ClassNotFoundException e){
            System.out.println("Loi: " + e.getMessage());
        }
        return null;
    }

    // Update
    public void updateUserOnline(Integer id){
        String sqlCommand = "UPDATE StaffStatus SET status = 'ONLINE' WHERE id = ?";

        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            statement.setInt(1, id);
            statement.executeUpdate();

        } catch(SQLException e){
            System.out.println("Loi: " + e.getMessage());
            e.printStackTrace();
        } catch(ClassNotFoundException e){
            System.out.println("Loi: " + e.getMessage());
        }
    }

    // Update
    public void updateUserOffline(Integer id){
        String sqlCommand = "UPDATE StaffStatus SET status = 'OFFLINE' WHERE id = ?";

        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            statement.setInt(1, id);
            statement.executeUpdate();

        } catch(SQLException e){
            System.out.println("Loi: " + e.getMessage());
            e.printStackTrace();
        } catch(ClassNotFoundException e){
            System.out.println("Loi: " + e.getMessage());
        }
    }

    public static void updateUserOfflineStatic(Integer id){
        String sqlCommand = "UPDATE StaffStatus SET status = 'OFFLINE' WHERE id = ?";

        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            statement.setInt(1, id);
            statement.executeUpdate();

        } catch(SQLException e){
            System.out.println("Loi: " + e.getMessage());
            e.printStackTrace();
        } catch(ClassNotFoundException e){
            System.out.println("Loi: " + e.getMessage());
        }
    }

    // Update
    public static boolean isUserAdmin(Integer id){
        String sqlCommand = "SELECT rolename FROM Users WHERE id = ?";
        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            statement.setInt(1, id);
            ResultSet result = statement.executeQuery();

            if(result.next()){
                return result.getString("rolename").equals("Admin");
            };
        } catch(SQLException e){
            System.out.println("Loi: " + e.getMessage());
            e.printStackTrace();
        } catch(ClassNotFoundException e){
            System.out.println("Loi: " + e.getMessage());
        }
        return false;
    }

    // Update
    public void printAllShifts(){
        String sqlCommand = """
                SELECT Users.id, Users.fullname, Users.phonenumber, ShiftCategory.shiftname, WorkingShift.workdate
                FROM Users
                LEFT JOIN WorkingShift ON Users.id = WorkingShift.user_id
                LEFT JOIN ShiftCategory ON WorkingShift.shift_category_id = ShiftCategory.shift_category_id
                LEFT JOIN StaffStatus ON Users.id = StaffStatus.id
                WHERE Users.rolename != "Admin" and StaffStatus.workingstatus = "ACTIVE"
                ORDER BY Users.id
                """;

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sqlCommand);
            ResultSet rs = ps.executeQuery()) {

            System.out.println(String.format("%-5s | %-20s | %-15s | %-20s | %-12s",
                                            "ID", "Ten", "So dien thoai", "Ca lam", "Ngay"));
            System.out.println("-".repeat(80));

            while(rs.next()){
                String shift = rs.getString("shiftname") != null ? rs.getString("shiftname") : "N/A";
                String date = rs.getString("workdate") != null ? rs.getString("workdate") : "N/A";
                
                System.out.println(String.format("%-5s | %-20s | %-15s | %-20s | %-12s", 
                    rs.getInt("id"),
                    rs.getString("fullname"),
                    rs.getString("phonenumber"),
                    shift,
                    date));
            }
        } catch(SQLException e){
            System.out.println("Loi: " + e.getMessage());
            e.printStackTrace();
        } catch(ClassNotFoundException e){
            System.out.println("Loi: " + e.getMessage());
        }
    }

    public boolean registerUserWorkingShift(Integer user_id, Integer shift_category_id, LocalDate workdate){
        String sqlCommand = """
                INSERT INTO WorkingShift (user_id, shift_category_id, workdate)
                SELECT Users.id, ?, ?
                FROM Users
                JOIN StaffStatus ON Users.id = StaffStatus.id 
                WHERE Users.id = ? 
                AND Users.rolename != 'Admin' 
                AND StaffStatus.workingstatus = 'ACTIVE'
                AND NOT EXISTS (
                    SELECT 1 FROM WorkingShift 
                    WHERE WorkingShift.user_id = ? 
                        AND WorkingShift.shift_category_id = ? 
                        AND WorkingShift.workdate = ?
                )
                """;
        
        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            statement.setInt(1, shift_category_id);
            statement.setObject(2, workdate);
            statement.setInt(3, user_id);
            
            statement.setInt(4, user_id);
            statement.setInt(5, shift_category_id);
            statement.setObject(6, workdate);
            
            int rowsAffected = statement.executeUpdate();
        
            if (rowsAffected > 0) {
                return true;
            } else {
                System.out.println("Ca lam nay da duoc dang ky truoc do.");
                return false;
            }            
        } catch(SQLException e){
            System.out.println("Loi: " + e.getMessage());
            e.printStackTrace();
        } catch(ClassNotFoundException e){
            System.out.println("Loi: " + e.getMessage());
        }
        return false;
    }

    public boolean unRegisterUserWorkingShift(Integer user_id, Integer shift_category_id, LocalDate workdate){
        String sqlCommand = """
                        DELETE FROM WorkingShift 
                        WHERE user_id = ? 
                        AND shift_category_id = ? 
                        AND workdate = ?""";
        
        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            statement.setInt(1, user_id);
            statement.setInt(2, shift_category_id);
            statement.setObject(3, workdate);
            
            return statement.executeUpdate() > 0;
            
        } catch(SQLException e){
            System.out.println("Loi: " + e.getMessage());
            e.printStackTrace();
        } catch(ClassNotFoundException e){
            System.out.println("Loi: " + e.getMessage());
        }
        return false;
    }

    // UC3: Read
    public ArrayList<UserInformation> getAllUsersActiveExceptAdmin(){
        ArrayList<UserInformation> userList = new ArrayList<>();
        String sqlCommand = """
                            SELECT * FROM Users 
                            LEFT JOIN StaffRole 
                            ON Users.id = StaffRole.id
                            LEFT JOIN StaffStatus
                            ON Users.id = StaffStatus.id
                            WHERE Users.rolename != ? and StaffStatus.workingstatus = "ACTIVE" """;

        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement statement = conn.prepareStatement(sqlCommand);
            statement.setString(1, "Admin");
            ResultSet result = statement.executeQuery();

            while(result.next()){
                java.sql.Date lastCheckinDateSql = result.getDate("last_checkin_date");
                LocalDate lastCheckinDate = lastCheckinDateSql != null ? lastCheckinDateSql.toLocalDate() : null;
                userList.add(new UserInformation(result.getInt("id"),
                                                result.getString("username"),
                                                result.getString("password"),
                                                result.getString("fullname"),
                                                result.getDate("birthday").toLocalDate(),
                                                result.getString("phonenumber"),
                                                result.getBigDecimal("salary"),
                                                result.getInt("workingdaynumber"),
                                                lastCheckinDate,
                                                result.getString("rolename"),
                                                result.getString("roletype"),
                                                result.getString("status"),
                                                result.getString("workingstatus")));
            }
        } catch(SQLException e){
            System.out.println("Loi: " + e.getMessage());
            e.printStackTrace();
        } catch(ClassNotFoundException e){
            System.out.println("Loi: " + e.getMessage());
        }
        return userList;
    }
}
